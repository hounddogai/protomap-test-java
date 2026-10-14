package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public final class TieredDriverForecastRules {
    private TieredDriverForecastRules() {}

    public static TieredDriverForecastValidator defaultTieredDriverForecastValidator() {
        return new TieredDriverForecastValidator(
                new ArrayList<>(List.of(
                        new TieredDriverForecastCodeLengthRule(16),
                        new TieredDriverForecastCostRangeRule(2.4, 2805.7),
                        new TieredDriverForecastRequiredSummaryRule("tiered driver forecast needs a value"),
                        new TieredDriverForecastAllowedCodeRule(new ArrayList<>(List.of("primary", "lenient"))),
                        new TieredDriverForecastNameLengthRule(120))));
    }
}
