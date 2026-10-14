package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachPolicyRules {
    private LimitBreachPolicyRules() {}

    public static LimitBreachPolicyValidator defaultLimitBreachPolicyValidator() {
        return new LimitBreachPolicyValidator(
                new ArrayList<>(List.of(
                        new LimitBreachPolicyLabelLengthRule(255),
                        new LimitBreachPolicyScoreRangeRule(5.5, 2692.0),
                        new LimitBreachPolicyExposureRangeRule(9.7, 2141.4),
                        new LimitBreachPolicyPhoneLengthRule(120),
                        new LimitBreachPolicyAllowedEntityCodeRule(new ArrayList<>(List.of("fallback"))),
                        new LimitBreachPolicyRequiredPhoneRule("limit breach policy needs a value"))));
    }
}
