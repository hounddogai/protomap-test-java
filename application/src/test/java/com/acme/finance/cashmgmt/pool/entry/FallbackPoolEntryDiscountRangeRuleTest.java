package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolEntryDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        FallbackPoolEntryDiscountRangeRule rule = new FallbackPoolEntryDiscountRangeRule(9.2, 1866.3);
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("x", "y");
        item.setDiscount(1867.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
