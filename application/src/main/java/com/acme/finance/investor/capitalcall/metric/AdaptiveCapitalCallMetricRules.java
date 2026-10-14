package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallMetricRules {
    private AdaptiveCapitalCallMetricRules() {}

    public static AdaptiveCapitalCallMetricValidator defaultAdaptiveCapitalCallMetricValidator() {
        return new AdaptiveCapitalCallMetricValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCapitalCallMetricQuantityRangeRule(1000, 1000),
                        new AdaptiveCapitalCallMetricRequiredCountryRule("adaptive capital call metric needs this field"),
                        new AdaptiveCapitalCallMetricCurrencyLengthRule(80),
                        new AdaptiveCapitalCallMetricCodeLengthRule(32))));
    }
}
