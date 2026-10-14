package com.acme.finance.fpna.driver.agreement;

public final class DriverMappings {
    private DriverMappings() {}

    /** Starts a driver mapping in status open. */
    public static DriverMapping newDriverMapping(String code, String title) {
        return new DriverMapping(code, title, "", "", 0, 0, 0.0, 0.0, DriverMappingStatus.OPEN);
    }
}
