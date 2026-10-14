package com.acme.finance.closeops.elimination.estimate;

public final class EliminationEstimates {
    private EliminationEstimates() {}

    /** Starts a elimination estimate in status idle. */
    public static EliminationEstimate newEliminationEstimate(String code, String name) {
        return new EliminationEstimate(code, name, 0, 0, false, false, 0.0, 0.0, 0, EliminationEstimateStatus.IDLE);
    }
}
