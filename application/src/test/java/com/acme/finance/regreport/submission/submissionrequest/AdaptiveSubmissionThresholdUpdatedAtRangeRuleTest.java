package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionThresholdUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AdaptiveSubmissionThresholdUpdatedAtRangeRule rule = new AdaptiveSubmissionThresholdUpdatedAtRangeRule(255, 3600);
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
