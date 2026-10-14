package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveDeferralCheckpointRequiredCodeRule rule = new AdaptiveDeferralCheckpointRequiredCodeRule("adaptive deferral checkpoint needs an entry");
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
