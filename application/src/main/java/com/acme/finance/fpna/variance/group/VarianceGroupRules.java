package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public final class VarianceGroupRules {
    private VarianceGroupRules() {}

    public static VarianceGroupValidator defaultVarianceGroupValidator() {
        return new VarianceGroupValidator(
                new ArrayList<>(List.of(
                        new VarianceGroupCodeLengthRule(1000),
                        new VarianceGroupDiscountRangeRule(3.6, 1806.8),
                        new VarianceGroupCodePrefixRule("Q"),
                        new VarianceGroupBudgetRangeRule(6.3, 1386.7),
                        new VarianceGroupTitleLengthRule(32),
                        new VarianceGroupRatioRangeRule(0.8, 201.5))));
    }
}
