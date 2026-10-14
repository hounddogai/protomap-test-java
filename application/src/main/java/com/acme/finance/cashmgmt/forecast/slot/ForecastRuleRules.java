package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public final class ForecastRuleRules {
    private ForecastRuleRules() {}

    public static ForecastRuleValidator defaultForecastRuleValidator() {
        return new ForecastRuleValidator(
                new ArrayList<>(List.of(
                        new ForecastRuleFxRateRangeRule(3.7, 4626.1),
                        new ForecastRuleRequiredCodeRule("forecast rule needs an entry"),
                        new ForecastRuleRequiredTitleRule("forecast rule needs this field"),
                        new ForecastRuleRequiredInvoiceRefRule("forecast rule needs an entry"),
                        new ForecastRuleCodeLengthRule(1000))));
    }
}
