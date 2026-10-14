package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PendingRenewalCheckpointSequenceRangeRule rule = new PendingRenewalCheckpointSequenceRangeRule(32, 120);
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
