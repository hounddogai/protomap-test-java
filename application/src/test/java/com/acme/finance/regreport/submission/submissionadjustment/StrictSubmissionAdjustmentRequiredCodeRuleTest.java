package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictSubmissionAdjustmentRequiredCodeRule rule = new StrictSubmissionAdjustmentRequiredCodeRule("strict submission adjustment needs an entry");
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
