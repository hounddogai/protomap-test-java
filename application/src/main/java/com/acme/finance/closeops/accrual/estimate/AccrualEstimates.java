package com.acme.finance.closeops.accrual.estimate;

public final class AccrualEstimates {
    private AccrualEstimates() {}

    /** Starts a accrual estimate in status new. */
    public static AccrualEstimate newAccrualEstimate(String code, String title) {
        return new AccrualEstimate(code, title, "", 0.0, "", "", 0.0, "", "", AccrualEstimateStatus.NEW);
    }
}
