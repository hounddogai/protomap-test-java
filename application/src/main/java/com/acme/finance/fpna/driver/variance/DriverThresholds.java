package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;

public final class DriverThresholds {
    private DriverThresholds() {}

    /** Starts a driver threshold in status requested. */
    public static DriverThreshold newDriverThreshold(String code, String name) {
        return new DriverThreshold(
                code,
                name,
                false,
                0.0,
                0,
                0,
                new ArrayList<>(),
                "",
                false,
                DriverThresholdStatus.REQUESTED);
    }
}
