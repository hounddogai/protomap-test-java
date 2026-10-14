package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class ManualLiquidityMetricRules {
    private ManualLiquidityMetricRules() {}

    public static ManualLiquidityMetricValidator defaultManualLiquidityMetricValidator() {
        return new ManualLiquidityMetricValidator(
                new ArrayList<>(List.of(
                        new ManualLiquidityMetricAmountRangeRule(5.3, 4295.3),
                        new ManualLiquidityMetricCodePrefixRule("OPS"),
                        new ManualLiquidityMetricRequiredCostCenterRule("manual liquidity metric needs a value"),
                        new ManualLiquidityMetricNameLengthRule(120),
                        new ManualLiquidityMetricCodeLengthRule(16))));
    }
}
