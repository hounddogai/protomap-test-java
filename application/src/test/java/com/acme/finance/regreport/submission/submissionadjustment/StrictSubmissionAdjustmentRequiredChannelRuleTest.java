package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionAdjustmentRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        StrictSubmissionAdjustmentRequiredChannelRule rule = new StrictSubmissionAdjustmentRequiredChannelRule("strict submission adjustment needs this field");
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
