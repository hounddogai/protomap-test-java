package com.acme.finance.fpna.driver.forecast;

import java.util.HashMap;

public final class DriverTiers {
    private DriverTiers() {}

    /** Starts a driver tier in status new. */
    public static DriverTier newDriverTier(String code, String title) {
        return new DriverTier(code, title, 0, 0.0, new HashMap<>(), "", "", 0, "", false, DriverTierStatus.NEW);
    }
}
