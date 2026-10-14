package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanBudgetRules {
    private FallbackHeadcountPlanBudgetRules() {}

    public static FallbackHeadcountPlanBudgetValidator defaultFallbackHeadcountPlanBudgetValidator() {
        return new FallbackHeadcountPlanBudgetValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanBudgetDiscountRangeRule(2.7, 142.7),
                        new FallbackHeadcountPlanBudgetThresholdRangeRule(3.4, 4917.7),
                        new FallbackHeadcountPlanBudgetCodePrefixRule("OPS"),
                        new FallbackHeadcountPlanBudgetRequiredCodeRule("fallback headcount plan budget needs a value"),
                        new FallbackHeadcountPlanBudgetCategoryLengthRule(16),
                        new FallbackHeadcountPlanBudgetRequiredTitleRule("fallback headcount plan budget needs this field"))));
    }
}
