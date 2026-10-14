package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public final class WeightedTaxReturnForecastRules {
    private WeightedTaxReturnForecastRules() {}

    public static WeightedTaxReturnForecastValidator defaultWeightedTaxReturnForecastValidator() {
        return new WeightedTaxReturnForecastValidator(
                new ArrayList<>(List.of(
                        new WeightedTaxReturnForecastWeightRangeRule(1.9, 2925.7),
                        new WeightedTaxReturnForecastRequiredReviewerRule("weighted tax return forecast needs this field"),
                        new WeightedTaxReturnForecastRequiredCodeRule("weighted tax return forecast needs this field"),
                        new WeightedTaxReturnForecastRequiredLabelRule("weighted tax return forecast needs an entry"),
                        new WeightedTaxReturnForecastTaxRateRangeRule(6.3, 310.4))));
    }
}
