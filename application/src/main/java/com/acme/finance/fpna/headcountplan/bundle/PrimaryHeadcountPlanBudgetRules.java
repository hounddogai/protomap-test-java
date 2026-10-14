package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryHeadcountPlanBudgetRules {
    private PrimaryHeadcountPlanBudgetRules() {}

    public static PrimaryHeadcountPlanBudgetValidator defaultPrimaryHeadcountPlanBudgetValidator() {
        return new PrimaryHeadcountPlanBudgetValidator(
                new ArrayList<>(List.of(
                        new PrimaryHeadcountPlanBudgetMinimumRangeRule(9.1, 4596.9),
                        new PrimaryHeadcountPlanBudgetCodePrefixRule("REF"),
                        new PrimaryHeadcountPlanBudgetOwnerIdLengthRule(16),
                        new PrimaryHeadcountPlanBudgetAllowedLabelRule(
                                new ArrayList<>(List.of("legacy", "batched", "scheduled"))))));
    }
}
