package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AccrualRecordRequiredTitleRule rule = new AccrualRecordRequiredTitleRule("accrual record needs this field");
        AccrualRecord item = AccrualRecords.newAccrualRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
