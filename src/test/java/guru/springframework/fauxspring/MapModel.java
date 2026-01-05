package guru.springframework.fauxspring;

import guru.springframework.sfgpetclinic.fauxspring.Model;
import org.apache.commons.lang3.NotImplementedException;

import java.util.HashMap;
import java.util.Map;

public class MapModel implements Model {

    public final Map<String, Object> model;

    public MapModel() {
        model = new HashMap<>();
    }

    @Override
    public void addAttribute(String key, Object o) {
        model.put(key, o);
    }

    @Override
    public void addAttribute(Object o) {
        throw new NotImplementedException("Method is not implemented yet - no context of how it should look like");
    }
}
