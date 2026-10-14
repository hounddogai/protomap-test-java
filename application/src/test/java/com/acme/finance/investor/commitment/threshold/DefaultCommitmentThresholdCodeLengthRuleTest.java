package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultCommitmentThresholdCodeLengthRule rule = new DefaultCommitmentThresholdCodeLengthRule(32);
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
