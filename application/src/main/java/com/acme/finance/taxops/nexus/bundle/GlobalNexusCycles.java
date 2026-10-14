package com.acme.finance.taxops.nexus.bundle;

public final class GlobalNexusCycles {
    private GlobalNexusCycles() {}

    /** Starts a global nexus cycle in status requested. */
    public static GlobalNexusCycle newGlobalNexusCycle(String code, String name) {
        return new GlobalNexusCycle(code, name, "", 0, 0.0, 0, 0, GlobalNexusCycleStatus.REQUESTED);
    }
}
