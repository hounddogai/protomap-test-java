package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityReviewRules {
    private LiquidityReviewRules() {}

    public static LiquidityReviewValidator defaultLiquidityReviewValidator() {
        return new LiquidityReviewValidator(
                new ArrayList<>(List.of(
                        new LiquidityReviewCodePrefixRule("REF"),
                        new LiquidityReviewCodeLengthRule(16),
                        new LiquidityReviewRequiredCodeRule("liquidity review needs this field"),
                        new LiquidityReviewRequiredRegionRule("liquidity review needs a value"))));
    }
}
