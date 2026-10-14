package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionEntryRequiredCodeRule rule = new CashPositionEntryRequiredCodeRule("cash position entry needs this field");
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
