package com.acme.finance.fpna.driver.metric;

public final class DriverTargets {
    private DriverTargets() {}

    /** Starts a driver target in status created. */
    public static DriverTarget newDriverTarget(String code, String name) {
        return new DriverTarget(code, name, "", 0, false, "", DriverTargetStatus.CREATED);
    }
}
