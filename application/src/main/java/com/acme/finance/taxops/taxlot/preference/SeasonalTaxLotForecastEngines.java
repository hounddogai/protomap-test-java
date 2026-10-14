package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalTaxLotForecastEngines {
    private SeasonalTaxLotForecastEngines() {}

    public static SeasonalTaxLotForecastEngine defaultSeasonalTaxLotForecastEngine(Registry flags) {
        return new SeasonalTaxLotForecastEngine(
                new ArrayList<>(List.of(
                        new SeasonalTaxLotForecastDiscountOffsetAdjuster(1.2),
                        new CapSeasonalTaxLotForecastAdjuster(14391.0),
                        new TitleSeasonalTaxLotForecastAdjuster(
                                new HashMap<>(Map.of("east", 1.31, "west", 1.09, "north", 0.72))),
                        new FlaggedSeasonalTaxLotForecastAdjuster(flags, "seasonal-tax-lot-forecast-adaptive", 2.6),
                        new PercentSeasonalTaxLotForecastAdjuster(-23.5),
                        new TieredSeasonalTaxLotForecastAdjuster(
                                new ArrayList<>(List.of(1826.0, 5867.0, 9225.0)),
                                new ArrayList<>(List.of(0.85, 1.1, 0.91))))),
                new ArrayList<>(),
                2.6,
                46623.4);
    }
}
