package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LiquiditySegmentRequiredNameRule rule = new LiquiditySegmentRequiredNameRule("liquidity segment needs a value");
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
