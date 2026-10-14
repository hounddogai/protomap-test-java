package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        AdaptiveDeferralCheckpointSummaryLengthRule rule = new AdaptiveDeferralCheckpointSummaryLengthRule(86400);
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
