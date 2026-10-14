package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionTierTitleLengthRule rule = new SubmissionTierTitleLengthRule(64);
        SubmissionTier item = SubmissionTiers.newSubmissionTier("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
