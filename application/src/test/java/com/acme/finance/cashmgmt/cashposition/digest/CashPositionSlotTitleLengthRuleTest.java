package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionSlotTitleLengthRule rule = new CashPositionSlotTitleLengthRule(32);
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
