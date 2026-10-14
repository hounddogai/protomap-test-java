package com.acme.finance.credit.covenant.tier;

public final class CappedCovenantCycles {
    private CappedCovenantCycles() {}

    /** Starts a capped covenant cycle in status open. */
    public static CappedCovenantCycle newCappedCovenantCycle(String code, String title) {
        return new CappedCovenantCycle(code, title, 0, 0, "", "", 0, 0.0, 0, 0.0, CappedCovenantCycleStatus.OPEN);
    }
}
