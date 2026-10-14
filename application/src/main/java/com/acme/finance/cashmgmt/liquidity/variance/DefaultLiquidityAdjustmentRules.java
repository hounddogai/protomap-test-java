package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public final class DefaultLiquidityAdjustmentRules {
    private DefaultLiquidityAdjustmentRules() {}

    public static DefaultLiquidityAdjustmentValidator defaultDefaultLiquidityAdjustmentValidator() {
        return new DefaultLiquidityAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DefaultLiquidityAdjustmentRequiredPhoneRule("default liquidity adjustment needs this field"),
                        new DefaultLiquidityAdjustmentTitleLengthRule(120),
                        new DefaultLiquidityAdjustmentCodeLengthRule(16),
                        new DefaultLiquidityAdjustmentPhoneLengthRule(1000),
                        new DefaultLiquidityAdjustmentRequiredTitleRule("default liquidity adjustment needs a value"),
                        new DefaultLiquidityAdjustmentRequiredChecksumRule("default liquidity adjustment needs a value"))));
    }
}
