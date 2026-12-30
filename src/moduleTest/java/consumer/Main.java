package consumer;

import java.util.List;
import org.sqids.Sqids;

public class Main {
    public static void main(String[] args) {
        Module module = Sqids.class.getModule();
        if (!"org.sqids".equals(module.getName()) || module.getDescriptor().isAutomatic()) {
            throw new AssertionError("Expected an explicit org.sqids module, got " + module);
        }

        Sqids sqids = Sqids.builder().build();
        List<Long> numbers = List.of(1L, 2L, 3L);
        String id = sqids.encode(numbers);
        if (!"86Rf07".equals(id) || !numbers.equals(sqids.decode(id))) {
            throw new AssertionError("Sqids round trip failed for " + id);
        }
    }
}
