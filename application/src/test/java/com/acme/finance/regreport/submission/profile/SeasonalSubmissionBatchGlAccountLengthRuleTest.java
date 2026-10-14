package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        SeasonalSubmissionBatchGlAccountLengthRule rule = new SeasonalSubmissionBatchGlAccountLengthRule(64);
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
