package com.acme.finance.closeops.elimination.entry;

public final class EliminationAdjustments {
    private EliminationAdjustments() {}

    /** Starts a elimination adjustment in status idle. */
    public static EliminationAdjustment newEliminationAdjustment(String code, String label) {
        return new EliminationAdjustment(code, label, 0.0, 0.0, 0, 0, EliminationAdjustmentStatus.IDLE);
    }
}
