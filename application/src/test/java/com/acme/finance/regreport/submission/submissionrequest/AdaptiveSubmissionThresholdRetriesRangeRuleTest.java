package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionThresholdRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AdaptiveSubmissionThresholdRetriesRangeRule rule = new AdaptiveSubmissionThresholdRetriesRangeRule(32, 3600);
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
