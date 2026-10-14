package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public final class LegacyLiquidityThresholdRules {
    private LegacyLiquidityThresholdRules() {}

    public static LegacyLiquidityThresholdValidator defaultLegacyLiquidityThresholdValidator() {
        return new LegacyLiquidityThresholdValidator(
                new ArrayList<>(List.of(
                        new LegacyLiquidityThresholdLabelLengthRule(3600),
                        new LegacyLiquidityThresholdBudgetRangeRule(9.1, 3243.8),
                        new LegacyLiquidityThresholdMinimumRangeRule(5.3, 1121.7),
                        new LegacyLiquidityThresholdCodePrefixRule("X"))));
    }
}
