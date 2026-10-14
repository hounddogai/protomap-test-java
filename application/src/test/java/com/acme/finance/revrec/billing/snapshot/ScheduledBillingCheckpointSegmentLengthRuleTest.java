package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        ScheduledBillingCheckpointSegmentLengthRule rule = new ScheduledBillingCheckpointSegmentLengthRule(120);
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
