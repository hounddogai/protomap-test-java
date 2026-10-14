package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public final class LiquiditySnapshotRules {
    private LiquiditySnapshotRules() {}

    public static LiquiditySnapshotValidator defaultLiquiditySnapshotValidator() {
        return new LiquiditySnapshotValidator(
                new ArrayList<>(List.of(
                        new LiquiditySnapshotCodePrefixRule("OPS"),
                        new LiquiditySnapshotBudgetRangeRule(8.3, 3507.8),
                        new LiquiditySnapshotRequiredCostCenterRule("liquidity snapshot needs a value"),
                        new LiquiditySnapshotRequiredCodeRule("liquidity snapshot needs this field"),
                        new LiquiditySnapshotRequiredUnitRule("liquidity snapshot needs this field"),
                        new LiquiditySnapshotAllowedCodeRule(new ArrayList<>(List.of("regional"))))));
    }
}
