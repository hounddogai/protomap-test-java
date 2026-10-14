package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PoolEntryRules {
    private PoolEntryRules() {}

    public static PoolEntryValidator defaultPoolEntryValidator() {
        return new PoolEntryValidator(
                new ArrayList<>(List.of(
                        new PoolEntryRequiredCodeRule("pool entry needs an entry"),
                        new PoolEntryRequiredLabelRule("pool entry needs an entry"),
                        new PoolEntryTitleLengthRule(86400),
                        new PoolEntryRetriesRangeRule(64, 255))));
    }
}
