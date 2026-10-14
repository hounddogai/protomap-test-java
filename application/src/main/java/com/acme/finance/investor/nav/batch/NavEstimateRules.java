package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public final class NavEstimateRules {
    private NavEstimateRules() {}

    public static NavEstimateValidator defaultNavEstimateValidator() {
        return new NavEstimateValidator(
                new ArrayList<>(List.of(
                        new NavEstimateRequiredPhoneRule("nav estimate needs an entry"),
                        new NavEstimateContactEmailLengthRule(1000),
                        new NavEstimateBudgetRangeRule(0.5, 103.9),
                        new NavEstimateRequiredContactEmailRule("nav estimate needs a value"))));
    }
}
