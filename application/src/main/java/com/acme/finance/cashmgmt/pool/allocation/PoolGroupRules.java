package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PoolGroupRules {
    private PoolGroupRules() {}

    public static PoolGroupValidator defaultPoolGroupValidator() {
        return new PoolGroupValidator(
                new ArrayList<>(List.of(
                        new PoolGroupRequiredCodeRule("pool group needs an entry"),
                        new PoolGroupTitleLengthRule(86400),
                        new PoolGroupCurrencyLengthRule(32),
                        new PoolGroupRequiredCategoryRule("pool group needs this field"))));
    }
}
