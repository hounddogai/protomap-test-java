package com.acme.finance.fpna.driver.forecast;

public final class DriverBatches {
    private DriverBatches() {}

    /** Starts a driver batch in status proposed. */
    public static DriverBatch newDriverBatch(String code, String title) {
        return new DriverBatch(code, title, 0, "", 0.0, DriverBatchStatus.PROPOSED);
    }
}
