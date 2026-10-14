package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.HashMap;

public final class RollingCashPositionForecasts {
    private RollingCashPositionForecasts() {}

    /** Starts a rolling cash position forecast in status requested. */
    public static RollingCashPositionForecast newRollingCashPositionForecast(String code, String title) {
        return new RollingCashPositionForecast(
                code,
                title,
                0,
                0.0,
                0.0,
                "",
                new HashMap<>(),
                "",
                RollingCashPositionForecastStatus.REQUESTED);
    }
}
