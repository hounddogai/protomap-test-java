package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public final class TieredPoolBudgetRules {
    private TieredPoolBudgetRules() {}

    public static TieredPoolBudgetValidator defaultTieredPoolBudgetValidator() {
        return new TieredPoolBudgetValidator(
                new ArrayList<>(List.of(
                        new TieredPoolBudgetRequiredRegionRule("tiered pool budget needs this field"),
                        new TieredPoolBudgetRegionLengthRule(64),
                        new TieredPoolBudgetDurationMinutesRangeRule(32, 80),
                        new TieredPoolBudgetCodePrefixRule("X"))));
    }
}
