package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalForecastReservationEngines {
    private RegionalForecastReservationEngines() {}

    public static RegionalForecastReservationEngine defaultRegionalForecastReservationEngine() {
        return new RegionalForecastReservationEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalForecastReservationAdjuster(
                                new ArrayList<>(List.of(2753.0, 8732.0)),
                                new ArrayList<>(List.of(1.11, 0.92))),
                        new PercentRegionalForecastReservationAdjuster(-7.0),
                        new RegionalForecastReservationFxRateOffsetAdjuster(1.07),
                        new CapRegionalForecastReservationAdjuster(9357.0),
                        new RoundingRegionalForecastReservationAdjuster(0.1),
                        new MinimumRegionalForecastReservationAdjuster(12.0))),
                new ArrayList<>(),
                3.3,
                36096.1);
    }
}
