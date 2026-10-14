package com.acme.finance.leasing.remeasurement.overrideitem;

public final class RemeasurementOverrides {
    private RemeasurementOverrides() {}

    /** Starts a remeasurement override in status open. */
    public static RemeasurementOverride newRemeasurementOverride(String code, String title) {
        return new RemeasurementOverride(code, title, 0, 0, 0.0, 0, 0, 0.0, RemeasurementOverrideStatus.OPEN);
    }
}
