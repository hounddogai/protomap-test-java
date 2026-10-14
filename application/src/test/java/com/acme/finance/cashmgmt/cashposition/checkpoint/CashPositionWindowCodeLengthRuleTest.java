package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionWindowCodeLengthRule rule = new CashPositionWindowCodeLengthRule(255);
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
