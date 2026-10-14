package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class NavForecastRules {
    private NavForecastRules() {}

    public static NavForecastValidator defaultNavForecastValidator() {
        return new NavForecastValidator(
                new ArrayList<>(List.of(
                        new NavForecastRequiredCodeRule("nav forecast needs an entry"),
                        new NavForecastWindowDaysRangeRule(120, 1000),
                        new NavForecastBatchSizeRangeRule(16, 80),
                        new NavForecastRequiredCurrencyRule("nav forecast needs an entry"))));
    }
}
