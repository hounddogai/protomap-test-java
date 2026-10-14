package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLiquidityMappingRules {
    private GlobalLiquidityMappingRules() {}

    public static GlobalLiquidityMappingValidator defaultGlobalLiquidityMappingValidator() {
        return new GlobalLiquidityMappingValidator(
                new ArrayList<>(List.of(
                        new GlobalLiquidityMappingAllowedRegionRule(new ArrayList<>(List.of("default"))),
                        new GlobalLiquidityMappingStartsAtRangeRule(80, 255),
                        new GlobalLiquidityMappingCodeLengthRule(80),
                        new GlobalLiquidityMappingRequiredRegionRule("global liquidity mapping needs an entry"),
                        new GlobalLiquidityMappingCodePrefixRule("OPS"))));
    }
}
