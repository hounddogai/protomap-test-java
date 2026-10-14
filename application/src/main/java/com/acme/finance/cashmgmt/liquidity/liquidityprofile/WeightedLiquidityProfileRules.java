package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public final class WeightedLiquidityProfileRules {
    private WeightedLiquidityProfileRules() {}

    public static WeightedLiquidityProfileValidator defaultWeightedLiquidityProfileValidator() {
        return new WeightedLiquidityProfileValidator(
                new ArrayList<>(List.of(
                        new WeightedLiquidityProfileNameLengthRule(86400),
                        new WeightedLiquidityProfileAllowedNameRule(new ArrayList<>(List.of("capped"))),
                        new WeightedLiquidityProfileRequiredCounterpartyRule("weighted liquidity profile needs a value"),
                        new WeightedLiquidityProfileRequiredDescriptionRule("weighted liquidity profile needs a value"),
                        new WeightedLiquidityProfileFxRateRangeRule(3.8, 1833.9))));
    }
}
