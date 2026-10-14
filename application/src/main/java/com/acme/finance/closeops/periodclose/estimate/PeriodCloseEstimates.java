package com.acme.finance.closeops.periodclose.estimate;

public final class PeriodCloseEstimates {
    private PeriodCloseEstimates() {}

    /** Starts a period close estimate in status open. */
    public static PeriodCloseEstimate newPeriodCloseEstimate(String code, String title) {
        return new PeriodCloseEstimate(code, title, 0.0, "", 0, "", "", 0, PeriodCloseEstimateStatus.OPEN);
    }
}
