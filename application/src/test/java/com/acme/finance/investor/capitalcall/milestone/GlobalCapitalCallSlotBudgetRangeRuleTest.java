package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        GlobalCapitalCallSlotBudgetRangeRule rule = new GlobalCapitalCallSlotBudgetRangeRule(7.1, 2795.8);
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("x", "y");
        item.setBudget(2797.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
