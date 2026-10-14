package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityRequestRules {
    private LiquidityRequestRules() {}

    public static LiquidityRequestValidator defaultLiquidityRequestValidator() {
        return new LiquidityRequestValidator(
                new ArrayList<>(List.of(
                        new LiquidityRequestTenorDaysRangeRule(64, 80),
                        new LiquidityRequestRequiredUnitRule("liquidity request needs a value"),
                        new LiquidityRequestAllowedUnitRule(new ArrayList<>()),
                        new LiquidityRequestExposureRangeRule(5.7, 959.3),
                        new LiquidityRequestQuantityRangeRule(16, 255))));
    }
}
