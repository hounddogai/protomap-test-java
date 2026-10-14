package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SubmissionBatchRequiredTitleRule rule = new SubmissionBatchRequiredTitleRule("submission batch needs a value");
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
