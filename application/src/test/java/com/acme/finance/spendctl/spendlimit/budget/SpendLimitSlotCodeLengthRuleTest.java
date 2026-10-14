package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitSlotCodeLengthRule rule = new SpendLimitSlotCodeLengthRule(16);
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
