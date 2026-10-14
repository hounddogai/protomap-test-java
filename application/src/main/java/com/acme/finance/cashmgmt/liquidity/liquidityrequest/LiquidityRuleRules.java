package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityRuleRules {
    private LiquidityRuleRules() {}

    public static LiquidityRuleValidator defaultLiquidityRuleValidator() {
        return new LiquidityRuleValidator(
                new ArrayList<>(List.of(
                        new LiquidityRuleCodeLengthRule(16),
                        new LiquidityRuleAllowedSourceRule(new ArrayList<>(List.of("scheduled"))),
                        new LiquidityRuleRequiredCodeRule("liquidity rule needs an entry"))));
    }
}
