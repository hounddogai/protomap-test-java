package com.acme.finance.fpna.driver.quota;

public final class DriverAdjustments {
    private DriverAdjustments() {}

    /** Starts a driver adjustment in status new. */
    public static DriverAdjustment newDriverAdjustment(String code, String title) {
        return new DriverAdjustment(code, title, "", 0, false, "", 0, DriverAdjustmentStatus.NEW);
    }
}
