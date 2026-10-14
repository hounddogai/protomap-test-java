package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FilingRecordLabelLengthRule rule = new FilingRecordLabelLengthRule(64);
        FilingRecord item = FilingRecords.newFilingRecord("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
