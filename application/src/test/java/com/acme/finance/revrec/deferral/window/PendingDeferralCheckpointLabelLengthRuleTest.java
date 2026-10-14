package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDeferralCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingDeferralCheckpointLabelLengthRule rule = new PendingDeferralCheckpointLabelLengthRule(64);
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
