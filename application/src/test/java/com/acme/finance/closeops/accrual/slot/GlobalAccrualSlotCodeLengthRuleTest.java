package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalAccrualSlotCodeLengthRule rule = new GlobalAccrualSlotCodeLengthRule(86400);
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
