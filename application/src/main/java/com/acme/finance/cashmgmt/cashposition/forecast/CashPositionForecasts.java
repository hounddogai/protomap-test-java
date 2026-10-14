package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.HashMap;

public final class CashPositionForecasts {
    private CashPositionForecasts() {}

    /** Starts a cash position forecast in status new. */
    public static CashPositionForecast newCashPositionForecast(String code, String title) {
        return new CashPositionForecast(
                code,
                title,
                false,
                0.0,
                "",
                "",
                0.0,
                new HashMap<>(),
                CashPositionForecastStatus.NEW);
    }
}
