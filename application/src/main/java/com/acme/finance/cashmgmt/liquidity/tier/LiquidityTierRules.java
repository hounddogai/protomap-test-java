package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityTierRules {
    private LiquidityTierRules() {}

    public static LiquidityTierValidator defaultLiquidityTierValidator() {
        return new LiquidityTierValidator(
                new ArrayList<>(List.of(
                        new LiquidityTierDescriptionLengthRule(32),
                        new LiquidityTierEntityCodeLengthRule(255),
                        new LiquidityTierRequiredCodeRule("liquidity tier needs a value"),
                        new LiquidityTierCodePrefixRule("REF"))));
    }
}
