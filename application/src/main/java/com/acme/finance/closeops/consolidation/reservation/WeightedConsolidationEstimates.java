package com.acme.finance.closeops.consolidation.reservation;

public final class WeightedConsolidationEstimates {
    private WeightedConsolidationEstimates() {}

    /** Starts a weighted consolidation estimate in status open. */
    public static WeightedConsolidationEstimate newWeightedConsolidationEstimate(String code, String label) {
        return new WeightedConsolidationEstimate(code, label, 0, false, 0.0, WeightedConsolidationEstimateStatus.OPEN);
    }
}
