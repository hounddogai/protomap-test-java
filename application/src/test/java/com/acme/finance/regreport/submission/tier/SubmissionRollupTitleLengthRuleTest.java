package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionRollupTitleLengthRule rule = new SubmissionRollupTitleLengthRule(3600);
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
