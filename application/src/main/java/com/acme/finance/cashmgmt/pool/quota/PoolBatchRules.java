package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public final class PoolBatchRules {
    private PoolBatchRules() {}

    public static PoolBatchValidator defaultPoolBatchValidator() {
        return new PoolBatchValidator(
                new ArrayList<>(List.of(
                        new PoolBatchCodeLengthRule(32),
                        new PoolBatchDescriptionLengthRule(64),
                        new PoolBatchVersionRangeRule(80, 120),
                        new PoolBatchRequiredDescriptionRule("pool batch needs a value"),
                        new PoolBatchAllowedSummaryRule(new ArrayList<>(List.of("batched", "default"))))));
    }
}
