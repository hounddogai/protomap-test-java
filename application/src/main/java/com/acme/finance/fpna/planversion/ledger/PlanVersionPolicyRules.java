package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionPolicyRules {
    private PlanVersionPolicyRules() {}

    public static PlanVersionPolicyValidator defaultPlanVersionPolicyValidator() {
        return new PlanVersionPolicyValidator(
                new ArrayList<>(List.of(
                        new PlanVersionPolicyFxRateRangeRule(2.3, 77.5),
                        new PlanVersionPolicyTitleLengthRule(16),
                        new PlanVersionPolicyRequiredTitleRule("plan version policy needs an entry"),
                        new PlanVersionPolicyRequiredCodeRule("plan version policy needs this field"),
                        new PlanVersionPolicyRequiredNameRule("plan version policy needs this field"),
                        new PlanVersionPolicyFloorValueRangeRule(8.8, 2710.5))));
    }
}
