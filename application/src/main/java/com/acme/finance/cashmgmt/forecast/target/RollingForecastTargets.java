package com.acme.finance.cashmgmt.forecast.target;

import java.util.HashMap;

public final class RollingForecastTargets {
    private RollingForecastTargets() {}

    /** Starts a rolling forecast target in status proposed. */
    public static RollingForecastTarget newRollingForecastTarget(String code, String label) {
        return new RollingForecastTarget(
                code,
                label,
                0,
                new HashMap<>(),
                0.0,
                0.0,
                RollingForecastTargetStatus.PROPOSED);
    }
}
