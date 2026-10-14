package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPoolPolicyRules {
    private FallbackPoolPolicyRules() {}

    public static FallbackPoolPolicyValidator defaultFallbackPoolPolicyValidator() {
        return new FallbackPoolPolicyValidator(
                new ArrayList<>(List.of(
                        new FallbackPoolPolicyInterestRateRangeRule(7.2, 848.8),
                        new FallbackPoolPolicyCodeLengthRule(120),
                        new FallbackPoolPolicyRequiredCodeRule("fallback pool policy needs a value"),
                        new FallbackPoolPolicyRequiredTitleRule("fallback pool policy needs a value"),
                        new FallbackPoolPolicyVersionRangeRule(16, 255),
                        new FallbackPoolPolicyRevisionRangeRule(80, 1000))));
    }
}
