package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;

public final class SeasonalTaxLotForecasts {
    private SeasonalTaxLotForecasts() {}

    /** Starts a seasonal tax lot forecast in status requested. */
    public static SeasonalTaxLotForecast newSeasonalTaxLotForecast(String code, String title) {
        return new SeasonalTaxLotForecast(
                code,
                title,
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                SeasonalTaxLotForecastStatus.REQUESTED);
    }
}
