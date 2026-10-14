package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public final class RollingLiquidityEntryRules {
    private RollingLiquidityEntryRules() {}

    public static RollingLiquidityEntryValidator defaultRollingLiquidityEntryValidator() {
        return new RollingLiquidityEntryValidator(
                new ArrayList<>(List.of(
                        new RollingLiquidityEntryCodePrefixRule("X"),
                        new RollingLiquidityEntrySequenceRangeRule(32, 80),
                        new RollingLiquidityEntryLocaleLengthRule(64),
                        new RollingLiquidityEntryCapacityRangeRule(16, 80))));
    }
}
