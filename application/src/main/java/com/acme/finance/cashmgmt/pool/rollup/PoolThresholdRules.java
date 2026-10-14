package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PoolThresholdRules {
    private PoolThresholdRules() {}

    public static PoolThresholdValidator defaultPoolThresholdValidator() {
        return new PoolThresholdValidator(
                new ArrayList<>(List.of(
                        new PoolThresholdTitleLengthRule(32),
                        new PoolThresholdCodePrefixRule("X"),
                        new PoolThresholdCountryLengthRule(16))));
    }
}
