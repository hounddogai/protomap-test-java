package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryForecastItemRules {
    private PrimaryForecastItemRules() {}

    public static PrimaryForecastItemValidator defaultPrimaryForecastItemValidator() {
        return new PrimaryForecastItemValidator(
                new ArrayList<>(List.of(
                        new PrimaryForecastItemCodePrefixRule("Q"),
                        new PrimaryForecastItemBudgetRangeRule(3.4, 3448.4),
                        new PrimaryForecastItemRequiredEntityCodeRule("primary forecast item needs a value"))));
    }
}
