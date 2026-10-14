package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualSubmissionRecordRequiredCodeRule rule = new ManualSubmissionRecordRequiredCodeRule("manual submission record needs an entry");
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
