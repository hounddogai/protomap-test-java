package com.acme.finance.leasing.remeasurement.metric;

public final class RemeasurementRequests {
    private RemeasurementRequests() {}

    /** Starts a remeasurement request in status created. */
    public static RemeasurementRequest newRemeasurementRequest(String code, String label) {
        return new RemeasurementRequest(
                code,
                label,
                "",
                "",
                0,
                "",
                "",
                0,
                0,
                0,
                false,
                RemeasurementRequestStatus.CREATED);
    }
}
