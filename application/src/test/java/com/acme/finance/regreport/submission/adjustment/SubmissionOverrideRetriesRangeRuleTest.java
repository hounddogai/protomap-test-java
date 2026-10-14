package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionOverrideRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        SubmissionOverrideRetriesRangeRule rule = new SubmissionOverrideRetriesRangeRule(255, 3600);
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
