package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public final class PoolQuotaRules {
    private PoolQuotaRules() {}

    public static PoolQuotaValidator defaultPoolQuotaValidator() {
        return new PoolQuotaValidator(
                new ArrayList<>(List.of(
                        new PoolQuotaUpdatedAtRangeRule(32, 120),
                        new PoolQuotaPriorityRangeRule(16, 1000),
                        new PoolQuotaRequiredRegionRule("pool quota needs a value"),
                        new PoolQuotaRequiredCodeRule("pool quota needs an entry"),
                        new PoolQuotaLabelLengthRule(1000))));
    }
}
