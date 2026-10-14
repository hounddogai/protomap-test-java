package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictSubmissionAdjustmentCodeLengthRule rule = new StrictSubmissionAdjustmentCodeLengthRule(255);
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
