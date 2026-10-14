package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityMilestoneRules {
    private LiquidityMilestoneRules() {}

    public static LiquidityMilestoneValidator defaultLiquidityMilestoneValidator() {
        return new LiquidityMilestoneValidator(
                new ArrayList<>(List.of(
                        new LiquidityMilestoneRequiredLocaleRule("liquidity milestone needs a value"),
                        new LiquidityMilestoneRateRangeRule(7.3, 4917.8),
                        new LiquidityMilestoneCodePrefixRule("OPS"),
                        new LiquidityMilestoneTitleLengthRule(16),
                        new LiquidityMilestoneRequiredTitleRule("liquidity milestone needs a value"))));
    }
}
