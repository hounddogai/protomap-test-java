package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastVarianceRules {
    private WeightedForecastVarianceRules() {}

    public static WeightedForecastVarianceValidator defaultWeightedForecastVarianceValidator() {
        return new WeightedForecastVarianceValidator(
                new ArrayList<>(List.of(
                        new WeightedForecastVarianceRequiredCodeRule("weighted forecast variance needs this field"),
                        new WeightedForecastVarianceGraceDaysRangeRule(3600, 86400),
                        new WeightedForecastVarianceRequiredLabelRule("weighted forecast variance needs an entry"),
                        new WeightedForecastVariancePrincipalRangeRule(0.4, 2071.2),
                        new WeightedForecastVarianceLabelLengthRule(64),
                        new WeightedForecastVarianceCodePrefixRule("Q"))));
    }
}
