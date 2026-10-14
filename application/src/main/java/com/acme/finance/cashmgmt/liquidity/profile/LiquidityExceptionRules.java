package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityExceptionRules {
    private LiquidityExceptionRules() {}

    public static LiquidityExceptionValidator defaultLiquidityExceptionValidator() {
        return new LiquidityExceptionValidator(
                new ArrayList<>(List.of(
                        new LiquidityExceptionCodePrefixRule("Q"),
                        new LiquidityExceptionRequiredUnitRule("liquidity exception needs this field"),
                        new LiquidityExceptionRequiredCodeRule("liquidity exception needs a value"),
                        new LiquidityExceptionRequiredNameRule("liquidity exception needs a value"),
                        new LiquidityExceptionApprovalLimitRangeRule(6.6, 2886.5),
                        new LiquidityExceptionNameLengthRule(64))));
    }
}
