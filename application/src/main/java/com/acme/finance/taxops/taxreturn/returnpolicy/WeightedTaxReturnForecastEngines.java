package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedTaxReturnForecastEngines {
    private WeightedTaxReturnForecastEngines() {}

    public static WeightedTaxReturnForecastEngine defaultWeightedTaxReturnForecastEngine(Registry flags) {
        return new WeightedTaxReturnForecastEngine(
                new ArrayList<>(List.of(
                        new CapWeightedTaxReturnForecastAdjuster(28005.0),
                        new TieredWeightedTaxReturnForecastAdjuster(
                                new ArrayList<>(List.of(2277.0, 2352.0)),
                                new ArrayList<>(List.of(1.0, 1.01))),
                        new RoundingWeightedTaxReturnForecastAdjuster(5.0),
                        new FlaggedWeightedTaxReturnForecastAdjuster(flags, "weighted-tax-return-forecast-batched", 7.4),
                        new SegmentWeightedTaxReturnForecastAdjuster(new HashMap<>(Map.of("north", 1.31))),
                        new PercentWeightedTaxReturnForecastAdjuster(23.2))),
                new ArrayList<>(),
                5.0,
                3999.1);
    }
}
