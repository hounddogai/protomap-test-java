package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityAdjustmentRules {
    private LiquidityAdjustmentRules() {}

    public static LiquidityAdjustmentValidator defaultLiquidityAdjustmentValidator() {
        return new LiquidityAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LiquidityAdjustmentLabelLengthRule(86400),
                        new LiquidityAdjustmentCodeLengthRule(120),
                        new LiquidityAdjustmentRequiredDescriptionRule("liquidity adjustment needs a value"),
                        new LiquidityAdjustmentDescriptionLengthRule(32))));
    }
}
