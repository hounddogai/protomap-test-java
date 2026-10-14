package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceReservationEngines {
    private VarianceReservationEngines() {}

    public static VarianceReservationEngine defaultVarianceReservationEngine(Registry flags) {
        return new VarianceReservationEngine(
                new ArrayList<>(List.of(
                        new FlaggedVarianceReservationAdjuster(flags, "variance-reservation-capped", -8.3),
                        new VarianceReservationRevisionOffsetAdjuster(0.04),
                        new CapVarianceReservationAdjuster(21925.0),
                        new CountryVarianceReservationAdjuster(
                                new HashMap<>(Map.of("west", 0.9, "south", 1.07, "online", 1.27))),
                        new TieredVarianceReservationAdjuster(
                                new ArrayList<>(List.of(2010.0, 4925.0)),
                                new ArrayList<>(List.of(1.06, 1.04))))),
                new ArrayList<>(),
                4.3,
                17707.7);
    }
}
