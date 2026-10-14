package com.acme.finance.fpna.driver.metric;

import java.util.HashMap;

public final class DriverEstimates {
    private DriverEstimates() {}

    /** Starts a driver estimate in status open. */
    public static DriverEstimate newDriverEstimate(String code, String label) {
        return new DriverEstimate(
                code,
                label,
                0.0,
                false,
                new HashMap<>(),
                "",
                "",
                "",
                "",
                "",
                0,
                DriverEstimateStatus.OPEN);
    }
}
