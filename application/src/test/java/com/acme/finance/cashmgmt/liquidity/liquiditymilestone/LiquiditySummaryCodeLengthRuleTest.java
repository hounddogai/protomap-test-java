package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquiditySummaryCodeLengthRule rule = new LiquiditySummaryCodeLengthRule(255);
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
