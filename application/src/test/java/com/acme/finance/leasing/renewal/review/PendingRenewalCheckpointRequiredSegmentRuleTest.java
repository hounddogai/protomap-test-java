package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        PendingRenewalCheckpointRequiredSegmentRule rule = new PendingRenewalCheckpointRequiredSegmentRule("pending renewal checkpoint needs an entry");
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
