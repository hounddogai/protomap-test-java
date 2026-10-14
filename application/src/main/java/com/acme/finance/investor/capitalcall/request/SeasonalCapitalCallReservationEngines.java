package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalCapitalCallReservationEngines {
    private SeasonalCapitalCallReservationEngines() {}

    public static SeasonalCapitalCallReservationEngine defaultSeasonalCapitalCallReservationEngine(Registry flags) {
        return new SeasonalCapitalCallReservationEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalCapitalCallReservationAdjuster(
                                flags,
                                "seasonal-capital-call-reservation-tiered",
                                7.0),
                        new PercentSeasonalCapitalCallReservationAdjuster(-8.8),
                        new MinimumSeasonalCapitalCallReservationAdjuster(5.7),
                        new CapSeasonalCapitalCallReservationAdjuster(10234.0),
                        new TieredSeasonalCapitalCallReservationAdjuster(
                                new ArrayList<>(List.of(2023.0, 2451.0, 5205.0, 6146.0)),
                                new ArrayList<>(List.of(1.0, 1.18, 0.99, 1.14))))),
                new ArrayList<>(),
                0.6,
                5225.8);
    }
}
