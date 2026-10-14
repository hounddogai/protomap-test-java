package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PoolMappingRules {
    private PoolMappingRules() {}

    public static PoolMappingValidator defaultPoolMappingValidator() {
        return new PoolMappingValidator(
                new ArrayList<>(List.of(
                        new PoolMappingRequiredLabelRule("pool mapping needs this field"),
                        new PoolMappingDurationMinutesRangeRule(16, 120),
                        new PoolMappingLabelLengthRule(64))));
    }
}
