package com.acme.finance.leasing.remeasurement.overrideitem;

public final class RemeasurementTargets {
    private RemeasurementTargets() {}

    /** Starts a remeasurement target in status open. */
    public static RemeasurementTarget newRemeasurementTarget(String code, String title) {
        return new RemeasurementTarget(code, title, 0, 0.0, "", 0.0, 0.0, 0, RemeasurementTargetStatus.OPEN);
    }
}
