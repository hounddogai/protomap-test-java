package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRightOfUseBudgetRules {
    private FallbackRightOfUseBudgetRules() {}

    public static FallbackRightOfUseBudgetValidator defaultFallbackRightOfUseBudgetValidator() {
        return new FallbackRightOfUseBudgetValidator(
                new ArrayList<>(List.of(
                        new FallbackRightOfUseBudgetRatioRangeRule(3.3, 1104.0),
                        new FallbackRightOfUseBudgetAllowedLabelRule(new ArrayList<>(List.of("strict", "fallback", "batched"))),
                        new FallbackRightOfUseBudgetCodePrefixRule("ACM"),
                        new FallbackRightOfUseBudgetSummaryLengthRule(1000),
                        new FallbackRightOfUseBudgetRequiredSummaryRule("fallback right of use budget needs an entry"),
                        new FallbackRightOfUseBudgetRequiredCodeRule("fallback right of use budget needs a value"))));
    }
}
