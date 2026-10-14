package com.acme.finance.investor.allocation.allocationwindow;

public final class WeightedAllocationEstimates {
    private WeightedAllocationEstimates() {}

    /** Starts a weighted allocation estimate in status draft. */
    public static WeightedAllocationEstimate newWeightedAllocationEstimate(String code, String label) {
        return new WeightedAllocationEstimate(code, label, 0.0, 0.0, false, "", WeightedAllocationEstimateStatus.DRAFT);
    }
}
