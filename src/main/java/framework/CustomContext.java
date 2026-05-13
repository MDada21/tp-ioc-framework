package framework;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class CustomContext {
    private Map<String, Object> container = new HashMap<>();

    public void instantiate(String className) throws Exception {
        Class<?> clazz = Class.forName(className);
        Object instance = clazz.getDeclaredConstructor().newInstance();
        container.put(clazz.getName(), instance);
    }

    public void injectDependencies() throws Exception {
        for (Object instance : container.values()) {
            Field[] fields = instance.getClass().getDeclaredFields();
            for (Field field : fields) {
                // Simulation d'injection par attribut (Field)
                for (Object dep : container.values()) {
                    if (field.getType().isInstance(dep)) {
                        field.setAccessible(true);
                        field.set(instance, dep);
                    }
                }
            }
        }
    }
    
    public Object getBean(Class<?> clazz) {
        return container.values().stream()
                .filter(clazz::isInstance)
                .findFirst()
                .orElse(null);
    }
}