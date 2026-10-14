package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingRecordCodeLengthRule rule = new FilingRecordCodeLengthRule(86400);
        FilingRecord item = FilingRecords.newFilingRecord("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
