package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachSummaryRules {
    private WeightedPolicyBreachSummaryRules() {}

    public static WeightedPolicyBreachSummaryValidator defaultWeightedPolicyBreachSummaryValidator() {
        return new WeightedPolicyBreachSummaryValidator(
                new ArrayList<>(List.of(
                        new WeightedPolicyBreachSummaryRequiredCodeRule("weighted policy breach summary needs a value"),
                        new WeightedPolicyBreachSummaryTitleLengthRule(1000),
                        new WeightedPolicyBreachSummaryCodePrefixRule("Q"),
                        new WeightedPolicyBreachSummarySummaryLengthRule(32),
                        new WeightedPolicyBreachSummaryBatchSizeRangeRule(32, 255))));
    }
}
