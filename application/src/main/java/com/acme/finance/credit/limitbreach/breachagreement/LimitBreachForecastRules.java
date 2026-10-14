package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachForecastRules {
    private LimitBreachForecastRules() {}

    public static LimitBreachForecastValidator defaultLimitBreachForecastValidator() {
        return new LimitBreachForecastValidator(
                new ArrayList<>(List.of(
                        new LimitBreachForecastLabelLengthRule(80),
                        new LimitBreachForecastAllowedCodeRule(new ArrayList<>()),
                        new LimitBreachForecastRequiredLabelRule("limit breach forecast needs this field"))));
    }
}
