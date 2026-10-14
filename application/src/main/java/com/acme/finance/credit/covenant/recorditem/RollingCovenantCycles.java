package com.acme.finance.credit.covenant.recorditem;

public final class RollingCovenantCycles {
    private RollingCovenantCycles() {}

    /** Starts a rolling covenant cycle in status proposed. */
    public static RollingCovenantCycle newRollingCovenantCycle(String code, String name) {
        return new RollingCovenantCycle(code, name, "", "", "", 0, RollingCovenantCycleStatus.PROPOSED);
    }
}
