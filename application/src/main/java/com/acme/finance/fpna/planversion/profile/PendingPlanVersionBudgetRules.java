package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public final class PendingPlanVersionBudgetRules {
    private PendingPlanVersionBudgetRules() {}

    public static PendingPlanVersionBudgetValidator defaultPendingPlanVersionBudgetValidator() {
        return new PendingPlanVersionBudgetValidator(
                new ArrayList<>(List.of(
                        new PendingPlanVersionBudgetRequiredCodeRule("pending plan version budget needs this field"),
                        new PendingPlanVersionBudgetCapacityRangeRule(80, 3600),
                        new PendingPlanVersionBudgetRatioRangeRule(8.9, 4213.3),
                        new PendingPlanVersionBudgetRequiredLabelRule("pending plan version budget needs this field"),
                        new PendingPlanVersionBudgetCodePrefixRule("ACM"),
                        new PendingPlanVersionBudgetLabelLengthRule(32))));
    }
}
