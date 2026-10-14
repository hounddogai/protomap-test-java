package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        AdaptiveDeferralCheckpointRequiredSourceRule rule = new AdaptiveDeferralCheckpointRequiredSourceRule("adaptive deferral checkpoint needs an entry");
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
