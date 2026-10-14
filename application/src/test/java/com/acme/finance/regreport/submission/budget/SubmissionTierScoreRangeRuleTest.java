package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionTierScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        SubmissionTierScoreRangeRule rule = new SubmissionTierScoreRangeRule(6.7, 652.0);
        SubmissionTier item = SubmissionTiers.newSubmissionTier("x", "y");
        item.setScore(653.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
