package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AdaptiveDeferralCheckpointRequiredSummaryRule rule = new AdaptiveDeferralCheckpointRequiredSummaryRule("adaptive deferral checkpoint needs an entry");
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
