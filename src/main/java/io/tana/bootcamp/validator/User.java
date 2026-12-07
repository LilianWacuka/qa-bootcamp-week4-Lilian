package io.tana.bootcamp.validator;

/**
 * A user profile. The settings can be missing (null).
 */
public class User {

    private final String name;
    private final Settings settings;

    public User(String name, Settings settings) {
        this.name = name;
        this.settings = settings;
    }

    public String getName() {
        return name;
    }

    public Settings getSettings() {
        return settings;
    }

    public Object getLabel() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLabel'");
    }
}
