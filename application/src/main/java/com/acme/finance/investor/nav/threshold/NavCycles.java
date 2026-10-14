package com.acme.finance.investor.nav.threshold;

public final class NavCycles {
    private NavCycles() {}

    /** Starts a nav cycle in status open. */
    public static NavCycle newNavCycle(String code, String name) {
        return new NavCycle(code, name, 0, 0.0, "", 0.0, 0.0, "", NavCycleStatus.OPEN);
    }
}
