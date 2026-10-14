package com.acme.finance.fpna.driver.driveroverride;

public final class DriverWindows {
    private DriverWindows() {}

    /** Starts a driver window in status created. */
    public static DriverWindow newDriverWindow(String code, String label) {
        return new DriverWindow(code, label, 0.0, 0.0, 0, "", 0, "", DriverWindowStatus.CREATED);
    }
}
