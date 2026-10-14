package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionSlotCodeLengthRule rule = new CashPositionSlotCodeLengthRule(16);
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
