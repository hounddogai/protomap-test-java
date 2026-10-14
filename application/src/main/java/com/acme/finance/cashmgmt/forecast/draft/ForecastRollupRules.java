package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public final class ForecastRollupRules {
    private ForecastRollupRules() {}

    public static ForecastRollupValidator defaultForecastRollupValidator() {
        return new ForecastRollupValidator(
                new ArrayList<>(List.of(
                        new ForecastRollupRequiredCurrencyRule("forecast rollup needs this field"),
                        new ForecastRollupAllowedExternalRefRule(new ArrayList<>(List.of("adaptive"))),
                        new ForecastRollupRequiredCodeRule("forecast rollup needs an entry"))));
    }
}
