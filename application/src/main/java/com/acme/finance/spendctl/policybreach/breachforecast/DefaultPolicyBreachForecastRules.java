package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPolicyBreachForecastRules {
    private DefaultPolicyBreachForecastRules() {}

    public static DefaultPolicyBreachForecastValidator defaultDefaultPolicyBreachForecastValidator() {
        return new DefaultPolicyBreachForecastValidator(
                new ArrayList<>(List.of(
                        new DefaultPolicyBreachForecastNameLengthRule(1000),
                        new DefaultPolicyBreachForecastRequiredCodeRule("default policy breach forecast needs a value"),
                        new DefaultPolicyBreachForecastAllowedInvoiceRefRule(new ArrayList<>()),
                        new DefaultPolicyBreachForecastThresholdRangeRule(5.6, 1508.1))));
    }
}
