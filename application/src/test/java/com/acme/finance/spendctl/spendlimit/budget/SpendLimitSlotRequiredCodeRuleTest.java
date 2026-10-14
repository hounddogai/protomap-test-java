package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitSlotRequiredCodeRule rule = new SpendLimitSlotRequiredCodeRule("spend limit slot needs an entry");
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
