package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityMetricRules {
    private LiquidityMetricRules() {}

    public static LiquidityMetricValidator defaultLiquidityMetricValidator() {
        return new LiquidityMetricValidator(
                new ArrayList<>(List.of(
                        new LiquidityMetricCodePrefixRule("Q"),
                        new LiquidityMetricNameLengthRule(80),
                        new LiquidityMetricRequiredNameRule("liquidity metric needs a value"))));
    }
}
