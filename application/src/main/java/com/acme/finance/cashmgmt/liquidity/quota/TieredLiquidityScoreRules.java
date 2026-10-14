package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public final class TieredLiquidityScoreRules {
    private TieredLiquidityScoreRules() {}

    public static TieredLiquidityScoreValidator defaultTieredLiquidityScoreValidator() {
        return new TieredLiquidityScoreValidator(
                new ArrayList<>(List.of(
                        new TieredLiquidityScoreCodeLengthRule(64),
                        new TieredLiquidityScoreRequiredCodeRule("tiered liquidity score needs a value"),
                        new TieredLiquidityScoreDurationMinutesRangeRule(255, 86400),
                        new TieredLiquidityScoreCodePrefixRule("REF"))));
    }
}
