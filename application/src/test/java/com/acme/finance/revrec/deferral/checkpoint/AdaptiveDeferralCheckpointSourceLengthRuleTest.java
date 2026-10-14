package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        AdaptiveDeferralCheckpointSourceLengthRule rule = new AdaptiveDeferralCheckpointSourceLengthRule(80);
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
