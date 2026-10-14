package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBatchFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        SubmissionBatchFiscalPeriodLengthRule rule = new SubmissionBatchFiscalPeriodLengthRule(32);
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("x", "y");
        item.setFiscalPeriod("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
