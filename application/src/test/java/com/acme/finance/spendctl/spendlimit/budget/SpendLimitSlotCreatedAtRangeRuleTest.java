package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitSlotCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        SpendLimitSlotCreatedAtRangeRule rule = new SpendLimitSlotCreatedAtRangeRule(16, 64);
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
