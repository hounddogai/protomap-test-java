package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityScoreSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        LiquidityScoreSequenceRangeRule rule = new LiquidityScoreSequenceRangeRule(32, 1000);
        LiquidityScore item = LiquidityScores.newLiquidityScore("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
