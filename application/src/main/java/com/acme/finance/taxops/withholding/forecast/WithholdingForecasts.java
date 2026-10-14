package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;

public final class WithholdingForecasts {
    private WithholdingForecasts() {}

    /** Starts a withholding forecast in status new. */
    public static WithholdingForecast newWithholdingForecast(String code, String title) {
        return new WithholdingForecast(
                code,
                title,
                0,
                "",
                new ArrayList<>(),
                "",
                0,
                0,
                0.0,
                WithholdingForecastStatus.NEW);
    }
}
