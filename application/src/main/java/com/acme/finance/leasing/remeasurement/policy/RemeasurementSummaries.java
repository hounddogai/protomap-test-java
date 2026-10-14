package com.acme.finance.leasing.remeasurement.policy;

public final class RemeasurementSummaries {
    private RemeasurementSummaries() {}

    /** Starts a remeasurement summary in status idle. */
    public static RemeasurementSummary newRemeasurementSummary(String code, String title) {
        return new RemeasurementSummary(code, title, 0.0, 0.0, false, 0, 0, 0, 0, RemeasurementSummaryStatus.IDLE);
    }
}
