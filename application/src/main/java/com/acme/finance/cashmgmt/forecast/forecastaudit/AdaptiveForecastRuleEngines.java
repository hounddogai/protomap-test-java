package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveForecastRuleEngines {
    private AdaptiveForecastRuleEngines() {}

    public static AdaptiveForecastRuleEngine defaultAdaptiveForecastRuleEngine(Registry flags) {
        return new AdaptiveForecastRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveForecastRuleAdjuster(23.1),
                        new CountryAdaptiveForecastRuleAdjuster(new HashMap<>(Map.of("south", 1.32, "east", 1.02))),
                        new FlaggedAdaptiveForecastRuleAdjuster(flags, "adaptive-forecast-rule-scheduled", 0.0),
                        new CapAdaptiveForecastRuleAdjuster(2317.0))),
                new ArrayList<>(),
                3.5,
                61388.9);
    }
}
