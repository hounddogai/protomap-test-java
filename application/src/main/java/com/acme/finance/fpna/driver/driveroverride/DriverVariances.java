package com.acme.finance.fpna.driver.driveroverride;

public final class DriverVariances {
    private DriverVariances() {}

    /** Starts a driver variance in status requested. */
    public static DriverVariance newDriverVariance(String code, String title) {
        return new DriverVariance(code, title, "", "", 0, "", false, DriverVarianceStatus.REQUESTED);
    }
}
