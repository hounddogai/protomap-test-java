package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionWindowRequiredNameRule rule = new CashPositionWindowRequiredNameRule("cash position window needs a value");
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
