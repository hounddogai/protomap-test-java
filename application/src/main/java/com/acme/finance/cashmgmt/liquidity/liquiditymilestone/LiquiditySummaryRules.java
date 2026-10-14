package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquiditySummaryRules {
    private LiquiditySummaryRules() {}

    public static LiquiditySummaryValidator defaultLiquiditySummaryValidator() {
        return new LiquiditySummaryValidator(
                new ArrayList<>(List.of(
                        new LiquiditySummaryCeilingRangeRule(5.2, 3601.6),
                        new LiquiditySummaryTitleLengthRule(64),
                        new LiquiditySummaryCodeLengthRule(16),
                        new LiquiditySummaryCodePrefixRule("X"),
                        new LiquiditySummaryRequiredTitleRule("liquidity summary needs this field"),
                        new LiquiditySummaryVersionRangeRule(255, 1000))));
    }
}
