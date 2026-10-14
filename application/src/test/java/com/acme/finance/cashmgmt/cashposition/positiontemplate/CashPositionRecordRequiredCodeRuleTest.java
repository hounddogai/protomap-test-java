package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionRecordRequiredCodeRule rule = new CashPositionRecordRequiredCodeRule("cash position record needs this field");
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
