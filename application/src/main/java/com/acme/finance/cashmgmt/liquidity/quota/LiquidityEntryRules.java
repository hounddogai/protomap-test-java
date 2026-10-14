package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityEntryRules {
    private LiquidityEntryRules() {}

    public static LiquidityEntryValidator defaultLiquidityEntryValidator() {
        return new LiquidityEntryValidator(
                new ArrayList<>(List.of(
                        new LiquidityEntryRequiredCodeRule("liquidity entry needs an entry"),
                        new LiquidityEntryAllowedCodeRule(new ArrayList<>(List.of("fallback", "strict"))),
                        new LiquidityEntryTitleLengthRule(64),
                        new LiquidityEntryRequiredCurrencyRule("liquidity entry needs a value"),
                        new LiquidityEntryWeightRangeRule(6.8, 4660.2))));
    }
}
