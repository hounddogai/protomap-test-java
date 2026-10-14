package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        DefaultSubmissionRollupStartsAtRangeRule rule = new DefaultSubmissionRollupStartsAtRangeRule(64, 1000);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
