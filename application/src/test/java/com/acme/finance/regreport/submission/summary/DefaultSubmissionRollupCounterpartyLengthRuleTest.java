package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DefaultSubmissionRollupCounterpartyLengthRule rule = new DefaultSubmissionRollupCounterpartyLengthRule(120);
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
