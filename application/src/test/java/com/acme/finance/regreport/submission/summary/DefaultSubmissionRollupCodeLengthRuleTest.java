package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultSubmissionRollupCodeLengthRule rule = new DefaultSubmissionRollupCodeLengthRule(80);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
