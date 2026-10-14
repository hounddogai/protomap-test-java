package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityScoreRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LiquidityScoreRequiredOwnerIdRule rule = new LiquidityScoreRequiredOwnerIdRule("liquidity score needs a value");
        LiquidityScore item = LiquidityScores.newLiquidityScore("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
