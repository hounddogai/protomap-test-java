package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ManualSubmissionRecordRequiredSummaryRule rule = new ManualSubmissionRecordRequiredSummaryRule("manual submission record needs this field");
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
