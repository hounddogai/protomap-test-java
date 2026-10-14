package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalForecastReservationEngines {
    private GlobalForecastReservationEngines() {}

    public static GlobalForecastReservationEngine defaultGlobalForecastReservationEngine(Registry flags) {
        return new GlobalForecastReservationEngine(
                new ArrayList<>(List.of(
                        new NameGlobalForecastReservationAdjuster(new HashMap<>(Map.of("central", 1.37, "south", 1.27))),
                        new FlaggedGlobalForecastReservationAdjuster(flags, "global-forecast-reservation-seasonal", -3.2),
                        new CapGlobalForecastReservationAdjuster(40077.0),
                        new RoundingGlobalForecastReservationAdjuster(0.5),
                        new GlobalForecastReservationLimitOffsetAdjuster(1.34),
                        new TieredGlobalForecastReservationAdjuster(
                                new ArrayList<>(List.of(3546.0, 5142.0, 7011.0, 8384.0)),
                                new ArrayList<>(List.of(1.06, 1.19, 0.84, 1.16))))),
                new ArrayList<>(),
                1.5,
                54867.5);
    }
}
