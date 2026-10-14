package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLiquidityScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredLiquidityScoreCodeLengthRule rule = new TieredLiquidityScoreCodeLengthRule(3600);
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
