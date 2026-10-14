package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedForecastReservationEngines {
    private WeightedForecastReservationEngines() {}

    public static WeightedForecastReservationEngine defaultWeightedForecastReservationEngine(Registry flags) {
        return new WeightedForecastReservationEngine(
                new ArrayList<>(List.of(
                        new WeightedForecastReservationDurationMinutesOffsetAdjuster(1.8),
                        new FlaggedWeightedForecastReservationAdjuster(flags, "weighted-forecast-reservation-tiered", 3.2),
                        new TieredWeightedForecastReservationAdjuster(
                                new ArrayList<>(List.of(1741.0, 8571.0)),
                                new ArrayList<>(List.of(1.18, 1.01))),
                        new MinimumWeightedForecastReservationAdjuster(8.2),
                        new RoundingWeightedForecastReservationAdjuster(0.1),
                        new ChannelWeightedForecastReservationAdjuster(new HashMap<>(Map.of("west", 1.1))))),
                new ArrayList<>(),
                1.8,
                65218.2);
    }
}
