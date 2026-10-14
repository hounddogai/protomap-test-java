package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxLotForecastEngines {
    private FallbackTaxLotForecastEngines() {}

    public static FallbackTaxLotForecastEngine defaultFallbackTaxLotForecastEngine(Registry flags) {
        return new FallbackTaxLotForecastEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackTaxLotForecastAdjuster(19.7),
                        new FallbackTaxLotForecastStartsAtOffsetAdjuster(1.11),
                        new FlaggedFallbackTaxLotForecastAdjuster(flags, "fallback-tax-lot-forecast-scheduled", 2.6),
                        new MinimumFallbackTaxLotForecastAdjuster(21.6),
                        new CapFallbackTaxLotForecastAdjuster(5862.0))),
                new ArrayList<>(),
                0.7,
                91417.4);
    }
}
