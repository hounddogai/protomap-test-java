package com.acme.finance.fpna.driver.overrideitem;

public final class DriverOverrides {
    private DriverOverrides() {}

    /** Starts a driver override in status planned. */
    public static DriverOverride newDriverOverride(String code, String title) {
        return new DriverOverride(code, title, "", 0.0, "", DriverOverrideStatus.PLANNED);
    }
}
