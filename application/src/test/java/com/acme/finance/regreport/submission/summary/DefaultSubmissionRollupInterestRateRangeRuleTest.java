package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        DefaultSubmissionRollupInterestRateRangeRule rule = new DefaultSubmissionRollupInterestRateRangeRule(0.3, 841.8);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setInterestRate(843.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
