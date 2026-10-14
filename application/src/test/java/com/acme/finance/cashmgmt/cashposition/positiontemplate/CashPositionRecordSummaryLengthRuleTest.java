package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRecordSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CashPositionRecordSummaryLengthRule rule = new CashPositionRecordSummaryLengthRule(255);
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
