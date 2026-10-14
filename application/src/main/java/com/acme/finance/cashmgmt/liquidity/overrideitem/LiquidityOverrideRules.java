package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityOverrideRules {
    private LiquidityOverrideRules() {}

    public static LiquidityOverrideValidator defaultLiquidityOverrideValidator() {
        return new LiquidityOverrideValidator(
                new ArrayList<>(List.of(
                        new LiquidityOverrideRequiredTitleRule("liquidity override needs a value"),
                        new LiquidityOverrideRequiredCodeRule("liquidity override needs this field"),
                        new LiquidityOverrideRequiredCounterpartyRule("liquidity override needs this field"))));
    }
}
