package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public final class TieredForecastMetricRules {
    private TieredForecastMetricRules() {}

    public static TieredForecastMetricValidator defaultTieredForecastMetricValidator() {
        return new TieredForecastMetricValidator(
                new ArrayList<>(List.of(
                        new TieredForecastMetricFloorValueRangeRule(3.1, 4246.3),
                        new TieredForecastMetricRequiredCodeRule("tiered forecast metric needs an entry"),
                        new TieredForecastMetricCodePrefixRule("OPS"),
                        new TieredForecastMetricRequiredNameRule("tiered forecast metric needs this field"))));
    }
}
