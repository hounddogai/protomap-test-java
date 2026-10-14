package com.acme.finance.closeops.elimination.cycle;

public final class EliminationCycles {
    private EliminationCycles() {}

    /** Starts a elimination cycle in status planned. */
    public static EliminationCycle newEliminationCycle(String code, String label) {
        return new EliminationCycle(code, label, 0.0, "", "", EliminationCycleStatus.PLANNED);
    }
}
