package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLiquidityEntryLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        RollingLiquidityEntryLocaleLengthRule rule = new RollingLiquidityEntryLocaleLengthRule(1000);
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("x", "y");
        item.setLocale("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
