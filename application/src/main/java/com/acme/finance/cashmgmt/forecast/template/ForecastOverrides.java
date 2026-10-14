package com.acme.finance.cashmgmt.forecast.template;

import java.util.HashMap;

public final class ForecastOverrides {
    private ForecastOverrides() {}

    /** Starts a forecast override in status planned. */
    public static ForecastOverride newForecastOverride(String code, String name) {
        return new ForecastOverride(
                code,
                name,
                0.0,
                "",
                new HashMap<>(),
                0.0,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                ForecastOverrideStatus.PLANNED);
    }
}
