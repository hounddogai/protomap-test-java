package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementRollups {
    private RemeasurementRollups() {}

    /** Starts a remeasurement rollup in status proposed. */
    public static RemeasurementRollup newRemeasurementRollup(String code, String title) {
        return new RemeasurementRollup(code, title, 0.0, 0, 0, 0.0, 0, RemeasurementRollupStatus.PROPOSED);
    }
}
