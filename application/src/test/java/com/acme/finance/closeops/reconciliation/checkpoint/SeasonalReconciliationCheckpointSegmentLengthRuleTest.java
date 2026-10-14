package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        SeasonalReconciliationCheckpointSegmentLengthRule rule = new SeasonalReconciliationCheckpointSegmentLengthRule(120);
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
