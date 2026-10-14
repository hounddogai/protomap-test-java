package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LiquidityScoreRequiredNameRule rule = new LiquidityScoreRequiredNameRule("liquidity score needs an entry");
        LiquidityScore item = LiquidityScores.newLiquidityScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
