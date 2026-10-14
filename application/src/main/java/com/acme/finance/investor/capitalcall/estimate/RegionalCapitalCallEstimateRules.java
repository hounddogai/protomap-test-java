package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCapitalCallEstimateRules {
    private RegionalCapitalCallEstimateRules() {}

    public static RegionalCapitalCallEstimateValidator defaultRegionalCapitalCallEstimateValidator() {
        return new RegionalCapitalCallEstimateValidator(
                new ArrayList<>(List.of(
                        new RegionalCapitalCallEstimateRequiredTitleRule("regional capital call estimate needs an entry"),
                        new RegionalCapitalCallEstimateGlAccountLengthRule(32),
                        new RegionalCapitalCallEstimateRequiredGlAccountRule("regional capital call estimate needs this field"),
                        new RegionalCapitalCallEstimateCostRangeRule(9.2, 4855.1))));
    }
}
