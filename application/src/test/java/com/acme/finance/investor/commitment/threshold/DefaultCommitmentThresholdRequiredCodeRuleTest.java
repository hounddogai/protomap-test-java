package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultCommitmentThresholdRequiredCodeRule rule = new DefaultCommitmentThresholdRequiredCodeRule("default commitment threshold needs an entry");
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
