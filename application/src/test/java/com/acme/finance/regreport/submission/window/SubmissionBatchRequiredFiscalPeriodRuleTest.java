package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBatchRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        SubmissionBatchRequiredFiscalPeriodRule rule = new SubmissionBatchRequiredFiscalPeriodRule("submission batch needs a value");
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
