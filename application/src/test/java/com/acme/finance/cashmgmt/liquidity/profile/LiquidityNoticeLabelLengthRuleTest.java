package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LiquidityNoticeLabelLengthRule rule = new LiquidityNoticeLabelLengthRule(16);
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
