package com.acme.finance.closeops.elimination.eliminationcycle;

public final class PrimaryEliminationCycles {
    private PrimaryEliminationCycles() {}

    /** Starts a primary elimination cycle in status idle. */
    public static PrimaryEliminationCycle newPrimaryEliminationCycle(String code, String label) {
        return new PrimaryEliminationCycle(
                code,
                label,
                "",
                "",
                0,
                "",
                0,
                "",
                "",
                0.0,
                "",
                PrimaryEliminationCycleStatus.IDLE);
    }
}
