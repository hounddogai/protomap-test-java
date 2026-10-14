package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityTemplateRules {
    private LiquidityTemplateRules() {}

    public static LiquidityTemplateValidator defaultLiquidityTemplateValidator() {
        return new LiquidityTemplateValidator(
                new ArrayList<>(List.of(
                        new LiquidityTemplateCodeLengthRule(120),
                        new LiquidityTemplateCreatedAtRangeRule(255, 86400),
                        new LiquidityTemplateCodePrefixRule("Q"),
                        new LiquidityTemplateRequiredCodeRule("liquidity template needs this field"))));
    }
}
