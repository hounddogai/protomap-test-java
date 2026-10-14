package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityMappingRules {
    private LiquidityMappingRules() {}

    public static LiquidityMappingValidator defaultLiquidityMappingValidator() {
        return new LiquidityMappingValidator(
                new ArrayList<>(List.of(
                        new LiquidityMappingCostCenterLengthRule(32),
                        new LiquidityMappingCodeLengthRule(255),
                        new LiquidityMappingCodePrefixRule("OPS"),
                        new LiquidityMappingRequiredCodeRule("liquidity mapping needs an entry"))));
    }
}
