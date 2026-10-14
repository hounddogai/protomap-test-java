package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualSubmissionRecordNameLengthRule rule = new ManualSubmissionRecordNameLengthRule(64);
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
