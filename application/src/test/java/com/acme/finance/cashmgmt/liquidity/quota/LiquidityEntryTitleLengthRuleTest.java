package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LiquidityEntryTitleLengthRule rule = new LiquidityEntryTitleLengthRule(120);
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
