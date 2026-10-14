package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTierRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        SubmissionTierRequiredRegionRule rule = new SubmissionTierRequiredRegionRule("submission tier needs this field");
        SubmissionTier item = SubmissionTiers.newSubmissionTier("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
