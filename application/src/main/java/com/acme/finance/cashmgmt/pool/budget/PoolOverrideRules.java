package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public final class PoolOverrideRules {
    private PoolOverrideRules() {}

    public static PoolOverrideValidator defaultPoolOverrideValidator() {
        return new PoolOverrideValidator(
                new ArrayList<>(List.of(
                        new PoolOverrideArchivedGuardRule(16),
                        new PoolOverrideRequiredCodeRule("pool override needs this field"),
                        new PoolOverrideAllowedFiscalPeriodRule(new ArrayList<>()),
                        new PoolOverrideCodePrefixRule("Q"),
                        new PoolOverrideRequiredLabelRule("pool override needs an entry"))));
    }
}
