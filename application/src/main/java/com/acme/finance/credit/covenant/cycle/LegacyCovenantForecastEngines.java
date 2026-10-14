package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCovenantForecastEngines {
    private LegacyCovenantForecastEngines() {}

    public static LegacyCovenantForecastEngine defaultLegacyCovenantForecastEngine(Registry flags) {
        return new LegacyCovenantForecastEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyCovenantForecastAdjuster(flags, "legacy-covenant-forecast-seasonal", 3.6),
                        new TitleLegacyCovenantForecastAdjuster(new HashMap<>(Map.of("central", 1.29))),
                        new MinimumLegacyCovenantForecastAdjuster(30.8),
                        new CapLegacyCovenantForecastAdjuster(20783.0))),
                new ArrayList<>(),
                0.0,
                61937.1);
    }
}
