package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingReservationEngines {
    private SeasonalFilingReservationEngines() {}

    public static SeasonalFilingReservationEngine defaultSeasonalFilingReservationEngine() {
        return new SeasonalFilingReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalFilingReservationAdjuster(1.0),
                        new TieredSeasonalFilingReservationAdjuster(
                                new ArrayList<>(List.of(2143.0, 2407.0)),
                                new ArrayList<>(List.of(1.13, 0.94))),
                        new CapSeasonalFilingReservationAdjuster(11306.0))),
                new ArrayList<>(),
                4.8,
                44470.0);
    }
}
