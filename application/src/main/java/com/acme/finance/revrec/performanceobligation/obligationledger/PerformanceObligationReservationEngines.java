package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationReservationEngines {
    private PerformanceObligationReservationEngines() {}

    public static PerformanceObligationReservationEngine defaultPerformanceObligationReservationEngine(Registry flags) {
        return new PerformanceObligationReservationEngine(
                new ArrayList<>(List.of(
                        new CapPerformanceObligationReservationAdjuster(32871.0),
                        new RoundingPerformanceObligationReservationAdjuster(1.0),
                        new CountryPerformanceObligationReservationAdjuster(new HashMap<>(Map.of("retail", 1.15))),
                        new TieredPerformanceObligationReservationAdjuster(
                                new ArrayList<>(List.of(2613.0, 4876.0, 7140.0)),
                                new ArrayList<>(List.of(0.95, 1.11, 0.8))),
                        new FlaggedPerformanceObligationReservationAdjuster(
                                flags,
                                "performance-obligation-reservation-regional",
                                -9.9))),
                new ArrayList<>(),
                3.8,
                49452.8);
    }
}
