package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDeferralCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingDeferralCheckpointRequiredNameRule rule = new PendingDeferralCheckpointRequiredNameRule("pending deferral checkpoint needs an entry");
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
