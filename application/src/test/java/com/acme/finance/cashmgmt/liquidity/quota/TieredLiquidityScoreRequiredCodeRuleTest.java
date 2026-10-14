package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLiquidityScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredLiquidityScoreRequiredCodeRule rule = new TieredLiquidityScoreRequiredCodeRule("tiered liquidity score needs a value");
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
