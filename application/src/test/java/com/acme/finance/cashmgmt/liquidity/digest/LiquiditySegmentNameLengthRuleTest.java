package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LiquiditySegmentNameLengthRule rule = new LiquiditySegmentNameLengthRule(80);
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
