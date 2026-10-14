package com.acme.finance.investor.fund.variance;

public final class ScheduledFundVariances {
    private ScheduledFundVariances() {}

    /** Starts a scheduled fund variance in status planned. */
    public static ScheduledFundVariance newScheduledFundVariance(String code, String title) {
        return new ScheduledFundVariance(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                ScheduledFundVarianceStatus.PLANNED);
    }
}
