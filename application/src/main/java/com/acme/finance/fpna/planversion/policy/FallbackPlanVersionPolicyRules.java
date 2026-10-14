package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPlanVersionPolicyRules {
    private FallbackPlanVersionPolicyRules() {}

    public static FallbackPlanVersionPolicyValidator defaultFallbackPlanVersionPolicyValidator() {
        return new FallbackPlanVersionPolicyValidator(
                new ArrayList<>(List.of(
                        new FallbackPlanVersionPolicyWindowDaysRangeRule(80, 86400),
                        new FallbackPlanVersionPolicyRequiredCodeRule("fallback plan version policy needs an entry"),
                        new FallbackPlanVersionPolicyLabelLengthRule(64),
                        new FallbackPlanVersionPolicyRequiredSegmentRule("fallback plan version policy needs this field"),
                        new FallbackPlanVersionPolicySegmentLengthRule(3600))));
    }
}
