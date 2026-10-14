package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public final class LenientForecastReservationEngines {
    private LenientForecastReservationEngines() {}

    public static LenientForecastReservationEngine defaultLenientForecastReservationEngine() {
        return new LenientForecastReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingLenientForecastReservationAdjuster(5.0),
                        new PercentLenientForecastReservationAdjuster(3.2),
                        new LenientForecastReservationValueDateOffsetAdjuster(0.37))),
                new ArrayList<>(),
                3.3,
                88141.7);
    }
}
