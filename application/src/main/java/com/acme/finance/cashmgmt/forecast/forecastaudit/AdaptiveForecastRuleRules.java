package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveForecastRuleRules {
    private AdaptiveForecastRuleRules() {}

    public static AdaptiveForecastRuleValidator defaultAdaptiveForecastRuleValidator() {
        return new AdaptiveForecastRuleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveForecastRuleRequiredContactEmailRule("adaptive forecast rule needs a value"),
                        new AdaptiveForecastRuleRequiredTitleRule("adaptive forecast rule needs a value"),
                        new AdaptiveForecastRuleNameLengthRule(64),
                        new AdaptiveForecastRuleContactEmailLengthRule(255),
                        new AdaptiveForecastRuleBudgetRangeRule(4.5, 2799.6))));
    }
}
