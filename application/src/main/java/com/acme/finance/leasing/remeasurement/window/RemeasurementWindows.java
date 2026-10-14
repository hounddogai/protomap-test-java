package com.acme.finance.leasing.remeasurement.window;

public final class RemeasurementWindows {
    private RemeasurementWindows() {}

    /** Starts a remeasurement window in status idle. */
    public static RemeasurementWindow newRemeasurementWindow(String code, String label) {
        return new RemeasurementWindow(code, label, 0, "", "", 0, RemeasurementWindowStatus.IDLE);
    }
}
