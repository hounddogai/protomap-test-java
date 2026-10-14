package com.acme.finance.closeops.periodclose.closerule;

public final class PeriodCloseThresholds {
    private PeriodCloseThresholds() {}

    /** Starts a period close threshold in status open. */
    public static PeriodCloseThreshold newPeriodCloseThreshold(String code, String title) {
        return new PeriodCloseThreshold(code, title, "", "", 0, 0, 0.0, 0, "", PeriodCloseThresholdStatus.OPEN);
    }
}
