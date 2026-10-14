package com.acme.finance.closeops.elimination.threshold;

public final class EliminationThresholds {
    private EliminationThresholds() {}

    /** Starts a elimination threshold in status draft. */
    public static EliminationThreshold newEliminationThreshold(String code, String name) {
        return new EliminationThreshold(code, name, "", 0, 0, 0.0, 0.0, EliminationThresholdStatus.DRAFT);
    }
}
