package com.acme.finance.kit.flags;

import java.util.HashMap;

public final class Flags {
    private Flags() {}

    public static Registry newRegistry() {
        return new Registry(new HashMap<>());
    }
}
