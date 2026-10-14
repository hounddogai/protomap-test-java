package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementNotices {
    private RemeasurementNotices() {}

    /** Starts a remeasurement notice in status idle. */
    public static RemeasurementNotice newRemeasurementNotice(String code, String name) {
        return new RemeasurementNotice(code, name, 0.0, "", 0, 0.0, RemeasurementNoticeStatus.IDLE);
    }
}
