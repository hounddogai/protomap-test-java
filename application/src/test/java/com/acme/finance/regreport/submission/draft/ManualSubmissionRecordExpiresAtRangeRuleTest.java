package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ManualSubmissionRecordExpiresAtRangeRule rule = new ManualSubmissionRecordExpiresAtRangeRule(64, 86400);
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
