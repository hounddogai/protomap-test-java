package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ForecastProfileRules {
    private ForecastProfileRules() {}

    public static ForecastProfileValidator defaultForecastProfileValidator() {
        return new ForecastProfileValidator(
                new ArrayList<>(List.of(
                        new ForecastProfileCodeLengthRule(3600),
                        new ForecastProfileWeightRangeRule(0.4, 2428.1),
                        new ForecastProfileCodePrefixRule("X"))));
    }
}
