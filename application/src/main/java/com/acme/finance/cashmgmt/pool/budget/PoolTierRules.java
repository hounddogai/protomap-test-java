package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public final class PoolTierRules {
    private PoolTierRules() {}

    public static PoolTierValidator defaultPoolTierValidator() {
        return new PoolTierValidator(
                new ArrayList<>(List.of(
                        new PoolTierCodePrefixRule("ACM"),
                        new PoolTierLabelLengthRule(255),
                        new PoolTierCodeLengthRule(255),
                        new PoolTierRateRangeRule(2.5, 4180.1),
                        new PoolTierRequiredCodeRule("pool tier needs this field"))));
    }
}
