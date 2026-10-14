package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PoolPolicyRules {
    private PoolPolicyRules() {}

    public static PoolPolicyValidator defaultPoolPolicyValidator() {
        return new PoolPolicyValidator(
                new ArrayList<>(List.of(
                        new PoolPolicyChannelLengthRule(32),
                        new PoolPolicyTitleLengthRule(32),
                        new PoolPolicyExternalRefLengthRule(120),
                        new PoolPolicyEndsAtRangeRule(16, 255),
                        new PoolPolicyCodePrefixRule("X"),
                        new PoolPolicyWeightRangeRule(1.2, 4156.4))));
    }
}
