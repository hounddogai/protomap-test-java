package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityEntryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        LiquidityEntryRequiredCurrencyRule rule = new LiquidityEntryRequiredCurrencyRule("liquidity entry needs this field");
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
