package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PoolRuleRules {
    private PoolRuleRules() {}

    public static PoolRuleValidator defaultPoolRuleValidator() {
        return new PoolRuleValidator(
                new ArrayList<>(List.of(
                        new PoolRuleChannelLengthRule(16),
                        new PoolRuleCodePrefixRule("ACM"),
                        new PoolRuleMinimumRangeRule(9.6, 2382.5),
                        new PoolRuleRequiredChannelRule("pool rule needs a value"),
                        new PoolRuleCodeLengthRule(80))));
    }
}
