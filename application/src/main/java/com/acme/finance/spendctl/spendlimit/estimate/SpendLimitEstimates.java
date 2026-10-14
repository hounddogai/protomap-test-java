package com.acme.finance.spendctl.spendlimit.estimate;

public final class SpendLimitEstimates {
    private SpendLimitEstimates() {}

    /** Starts a spend limit estimate in status idle. */
    public static SpendLimitEstimate newSpendLimitEstimate(String code, String label) {
        return new SpendLimitEstimate(code, label, "", 0, false, SpendLimitEstimateStatus.IDLE);
    }
}
