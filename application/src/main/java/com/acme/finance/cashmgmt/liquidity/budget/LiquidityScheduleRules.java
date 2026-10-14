package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityScheduleRules {
    private LiquidityScheduleRules() {}

    public static LiquidityScheduleValidator defaultLiquidityScheduleValidator() {
        return new LiquidityScheduleValidator(
                new ArrayList<>(List.of(
                        new LiquidityScheduleVersionRangeRule(16, 64),
                        new LiquidityScheduleNameLengthRule(1000),
                        new LiquidityScheduleAllowedNameRule(new ArrayList<>(List.of("rolling", "tiered", "pending"))))));
    }
}
