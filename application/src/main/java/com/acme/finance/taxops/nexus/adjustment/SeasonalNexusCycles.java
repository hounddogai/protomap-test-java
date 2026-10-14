package com.acme.finance.taxops.nexus.adjustment;

public final class SeasonalNexusCycles {
    private SeasonalNexusCycles() {}

    /** Starts a seasonal nexus cycle in status draft. */
    public static SeasonalNexusCycle newSeasonalNexusCycle(String code, String name) {
        return new SeasonalNexusCycle(code, name, 0, 0, "", 0.0, 0, SeasonalNexusCycleStatus.DRAFT);
    }
}
