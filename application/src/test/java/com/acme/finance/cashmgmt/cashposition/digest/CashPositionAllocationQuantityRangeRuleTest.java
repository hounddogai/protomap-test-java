package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAllocationQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        CashPositionAllocationQuantityRangeRule rule = new CashPositionAllocationQuantityRangeRule(16, 64);
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("x", "y");
        item.setQuantity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
