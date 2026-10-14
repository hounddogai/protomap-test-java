package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotForecastEngines {
    private TaxLotForecastEngines() {}

    public static TaxLotForecastEngine defaultTaxLotForecastEngine() {
        return new TaxLotForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxLotForecastAdjuster(1.0),
                        new MinimumTaxLotForecastAdjuster(14.0),
                        new PercentTaxLotForecastAdjuster(24.7),
                        new CapTaxLotForecastAdjuster(35717.0),
                        new SourceTaxLotForecastAdjuster(new HashMap<>(Map.of("south", 0.84))),
                        new TaxLotForecastAmountOffsetAdjuster(0.8))),
                new ArrayList<>(),
                1.9,
                14682.9);
    }
}
