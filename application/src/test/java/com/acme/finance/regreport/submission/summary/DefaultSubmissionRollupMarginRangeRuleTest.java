package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        DefaultSubmissionRollupMarginRangeRule rule = new DefaultSubmissionRollupMarginRangeRule(3.8, 3093.7);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setMargin(3095.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
