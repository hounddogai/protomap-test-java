package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLiquidityMetricRules {
    private SeasonalLiquidityMetricRules() {}

    public static SeasonalLiquidityMetricValidator defaultSeasonalLiquidityMetricValidator() {
        return new SeasonalLiquidityMetricValidator(
                new ArrayList<>(List.of(
                        new SeasonalLiquidityMetricThresholdRangeRule(2.2, 2608.0),
                        new SeasonalLiquidityMetricCodePrefixRule("OPS"),
                        new SeasonalLiquidityMetricAllowedNameRule(new ArrayList<>(List.of("pending", "pending"))),
                        new SeasonalLiquidityMetricUpdatedAtRangeRule(1000, 3600),
                        new SeasonalLiquidityMetricTenorDaysRangeRule(16, 16))));
    }
}
