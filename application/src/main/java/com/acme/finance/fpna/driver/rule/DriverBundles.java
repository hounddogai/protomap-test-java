package com.acme.finance.fpna.driver.rule;

public final class DriverBundles {
    private DriverBundles() {}

    /** Starts a driver bundle in status open. */
    public static DriverBundle newDriverBundle(String code, String label) {
        return new DriverBundle(code, label, 0.0, 0, 0, "", 0, 0, DriverBundleStatus.OPEN);
    }
}
