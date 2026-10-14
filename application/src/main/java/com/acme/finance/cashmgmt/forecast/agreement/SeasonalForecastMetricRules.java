package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalForecastMetricRules {
    private SeasonalForecastMetricRules() {}

    public static SeasonalForecastMetricValidator defaultSeasonalForecastMetricValidator() {
        return new SeasonalForecastMetricValidator(
                new ArrayList<>(List.of(
                        new SeasonalForecastMetricAllowedLabelRule(new ArrayList<>(List.of("adaptive"))),
                        new SeasonalForecastMetricRequiredLabelRule("seasonal forecast metric needs an entry"),
                        new SeasonalForecastMetricRequiredCodeRule("seasonal forecast metric needs a value"),
                        new SeasonalForecastMetricCodePrefixRule("X"),
                        new SeasonalForecastMetricRequiredExternalRefRule("seasonal forecast metric needs a value"))));
    }
}
