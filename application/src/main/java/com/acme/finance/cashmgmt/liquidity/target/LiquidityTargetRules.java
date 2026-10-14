package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityTargetRules {
    private LiquidityTargetRules() {}

    public static LiquidityTargetValidator defaultLiquidityTargetValidator() {
        return new LiquidityTargetValidator(
                new ArrayList<>(List.of(
                        new LiquidityTargetSegmentLengthRule(120),
                        new LiquidityTargetCodePrefixRule("X"),
                        new LiquidityTargetCodeLengthRule(255),
                        new LiquidityTargetRevisionRangeRule(16, 64))));
    }
}
