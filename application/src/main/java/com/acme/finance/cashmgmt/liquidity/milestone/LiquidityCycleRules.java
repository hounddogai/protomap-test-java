package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityCycleRules {
    private LiquidityCycleRules() {}

    public static LiquidityCycleValidator defaultLiquidityCycleValidator() {
        return new LiquidityCycleValidator(
                new ArrayList<>(List.of(
                        new LiquidityCycleAllowedUnitRule(new ArrayList<>(List.of("default", "tiered", "manual"))),
                        new LiquidityCycleRequiredCodeRule("liquidity cycle needs an entry"),
                        new LiquidityCycleLabelLengthRule(16),
                        new LiquidityCycleValueDateRangeRule(80, 3600))));
    }
}
