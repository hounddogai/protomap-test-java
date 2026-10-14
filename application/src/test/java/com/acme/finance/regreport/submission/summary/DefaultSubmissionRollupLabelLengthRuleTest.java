package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultSubmissionRollupLabelLengthRule rule = new DefaultSubmissionRollupLabelLengthRule(80);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
