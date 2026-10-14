package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySegmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LiquiditySegmentChecksumLengthRule rule = new LiquiditySegmentChecksumLengthRule(32);
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
