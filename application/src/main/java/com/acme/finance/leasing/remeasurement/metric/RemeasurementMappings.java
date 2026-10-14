package com.acme.finance.leasing.remeasurement.metric;

public final class RemeasurementMappings {
    private RemeasurementMappings() {}

    /** Starts a remeasurement mapping in status open. */
    public static RemeasurementMapping newRemeasurementMapping(String code, String title) {
        return new RemeasurementMapping(code, title, 0, "", 0, "", 0, 0.0, 0.0, RemeasurementMappingStatus.OPEN);
    }
}
