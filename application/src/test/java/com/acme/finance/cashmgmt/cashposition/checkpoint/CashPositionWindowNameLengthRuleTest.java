package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CashPositionWindowNameLengthRule rule = new CashPositionWindowNameLengthRule(3600);
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
