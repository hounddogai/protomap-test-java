package com.acme.finance.leasing.remeasurement.summary;

public final class CappedRemeasurementSummaries {
    private CappedRemeasurementSummaries() {}

    /** Starts a capped remeasurement summary in status requested. */
    public static CappedRemeasurementSummary newCappedRemeasurementSummary(String code, String label) {
        return new CappedRemeasurementSummary(
                code,
                label,
                "",
                "",
                "",
                "",
                "",
                0.0,
                CappedRemeasurementSummaryStatus.REQUESTED);
    }
}
