package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityEntryRequiredCodeRule rule = new LiquidityEntryRequiredCodeRule("liquidity entry needs this field");
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
