package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLiquidityScoreDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TieredLiquidityScoreDurationMinutesRangeRule rule = new TieredLiquidityScoreDurationMinutesRangeRule(16, 3600);
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
