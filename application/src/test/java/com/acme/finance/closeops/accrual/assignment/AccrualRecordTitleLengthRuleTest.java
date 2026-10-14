package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AccrualRecordTitleLengthRule rule = new AccrualRecordTitleLengthRule(255);
        AccrualRecord item = AccrualRecords.newAccrualRecord("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
