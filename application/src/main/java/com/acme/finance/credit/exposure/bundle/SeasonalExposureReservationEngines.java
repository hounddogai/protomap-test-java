package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalExposureReservationEngines {
    private SeasonalExposureReservationEngines() {}

    public static SeasonalExposureReservationEngine defaultSeasonalExposureReservationEngine() {
        return new SeasonalExposureReservationEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalExposureReservationAdjuster(
                                new ArrayList<>(List.of(2376.0, 5407.0, 7754.0, 8428.0)),
                                new ArrayList<>(List.of(1.07, 0.84, 0.89, 0.96))),
                        new CountrySeasonalExposureReservationAdjuster(new HashMap<>(Map.of("retail", 0.73, "south", 1.16))),
                        new SeasonalExposureReservationTenorDaysOffsetAdjuster(1.77),
                        new RoundingSeasonalExposureReservationAdjuster(0.25))),
                new ArrayList<>(),
                0.1,
                5757.9);
    }
}
