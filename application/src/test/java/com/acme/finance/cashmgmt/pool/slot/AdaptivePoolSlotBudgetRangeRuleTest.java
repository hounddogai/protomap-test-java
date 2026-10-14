package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AdaptivePoolSlotBudgetRangeRule rule = new AdaptivePoolSlotBudgetRangeRule(3.5, 2764.1);
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("x", "y");
        item.setBudget(2765.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
