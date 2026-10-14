package com.acme.finance.closeops.periodclose.variance;

public final class PeriodCloseVariances {
    private PeriodCloseVariances() {}

    /** Starts a period close variance in status planned. */
    public static PeriodCloseVariance newPeriodCloseVariance(String code, String title) {
        return new PeriodCloseVariance(
                code,
                title,
                "",
                "",
                false,
                "",
                0,
                0,
                0.0,
                0,
                "",
                PeriodCloseVarianceStatus.PLANNED);
    }
}
