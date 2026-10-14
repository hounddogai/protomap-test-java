package com.acme.finance.credit.covenant.cycle;

public final class CovenantCycles {
    private CovenantCycles() {}

    /** Starts a covenant cycle in status requested. */
    public static CovenantCycle newCovenantCycle(String code, String label) {
        return new CovenantCycle(code, label, "", "", 0, 0.0, CovenantCycleStatus.REQUESTED);
    }
}
