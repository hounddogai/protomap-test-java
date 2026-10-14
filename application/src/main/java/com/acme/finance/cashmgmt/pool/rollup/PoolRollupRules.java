package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PoolRollupRules {
    private PoolRollupRules() {}

    public static PoolRollupValidator defaultPoolRollupValidator() {
        return new PoolRollupValidator(
                new ArrayList<>(List.of(
                        new PoolRollupStartsAtRangeRule(64, 80),
                        new PoolRollupCeilingRangeRule(2.8, 1323.6),
                        new PoolRollupCodeLengthRule(120),
                        new PoolRollupRequiredCodeRule("pool rollup needs an entry"),
                        new PoolRollupAllowedNameRule(new ArrayList<>()),
                        new PoolRollupRequiredNameRule("pool rollup needs a value"))));
    }
}
