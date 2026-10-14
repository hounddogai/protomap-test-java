package com.acme.finance.leasing.remeasurement.agreement;

public final class RemeasurementBaselines {
    private RemeasurementBaselines() {}

    /** Starts a remeasurement baseline in status idle. */
    public static RemeasurementBaseline newRemeasurementBaseline(String code, String title) {
        return new RemeasurementBaseline(code, title, 0.0, 0.0, false, RemeasurementBaselineStatus.IDLE);
    }
}
