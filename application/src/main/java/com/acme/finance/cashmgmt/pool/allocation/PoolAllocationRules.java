package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PoolAllocationRules {
    private PoolAllocationRules() {}

    public static PoolAllocationValidator defaultPoolAllocationValidator() {
        return new PoolAllocationValidator(
                new ArrayList<>(List.of(
                        new PoolAllocationAllowedEntityCodeRule(new ArrayList<>()),
                        new PoolAllocationStartsAtRangeRule(32, 3600),
                        new PoolAllocationRequiredEntityCodeRule("pool allocation needs an entry"),
                        new PoolAllocationRequiredCodeRule("pool allocation needs a value"),
                        new PoolAllocationTitleLengthRule(3600))));
    }
}
