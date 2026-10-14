package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ForecastManifestRules {
    private ForecastManifestRules() {}

    public static ForecastManifestValidator defaultForecastManifestValidator() {
        return new ForecastManifestValidator(
                new ArrayList<>(List.of(
                        new ForecastManifestRequiredContactEmailRule("forecast manifest needs this field"),
                        new ForecastManifestAmountRangeRule(0.1, 799.4),
                        new ForecastManifestAllowedNameRule(new ArrayList<>(List.of("pending", "primary", "regional"))),
                        new ForecastManifestRequiredNameRule("forecast manifest needs a value"))));
    }
}
