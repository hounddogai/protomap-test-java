package com.acme.finance.leasing.rightofuse.preference;

import java.util.HashMap;

public final class RightOfUseForecasts {
    private RightOfUseForecasts() {}

    /** Starts a right of use forecast in status planned. */
    public static RightOfUseForecast newRightOfUseForecast(String code, String name) {
        return new RightOfUseForecast(
                code,
                name,
                new HashMap<>(),
                0,
                0.0,
                "",
                0,
                0.0,
                0,
                RightOfUseForecastStatus.PLANNED);
    }
}
