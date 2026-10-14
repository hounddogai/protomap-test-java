package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public final class LiquiditySegmentRules {
    private LiquiditySegmentRules() {}

    public static LiquiditySegmentValidator defaultLiquiditySegmentValidator() {
        return new LiquiditySegmentValidator(
                new ArrayList<>(List.of(
                        new LiquiditySegmentNameLengthRule(1000),
                        new LiquiditySegmentCodePrefixRule("REF"),
                        new LiquiditySegmentChecksumLengthRule(16),
                        new LiquiditySegmentRequiredNameRule("liquidity segment needs a value"))));
    }
}
