package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualRecordRequiredCodeRule rule = new AccrualRecordRequiredCodeRule("accrual record needs an entry");
        AccrualRecord item = AccrualRecords.newAccrualRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
