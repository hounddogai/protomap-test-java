package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanPolicyRules {
    private PendingHeadcountPlanPolicyRules() {}

    public static PendingHeadcountPlanPolicyValidator defaultPendingHeadcountPlanPolicyValidator() {
        return new PendingHeadcountPlanPolicyValidator(
                new ArrayList<>(List.of(
                        new PendingHeadcountPlanPolicyTitleLengthRule(16),
                        new PendingHeadcountPlanPolicyRequiredTimezoneRule("pending headcount plan policy needs an entry"),
                        new PendingHeadcountPlanPolicyRequiredTitleRule("pending headcount plan policy needs an entry"),
                        new PendingHeadcountPlanPolicyThresholdRangeRule(0.9, 1187.5),
                        new PendingHeadcountPlanPolicyRequiredCodeRule("pending headcount plan policy needs this field"))));
    }
}
