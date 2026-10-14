package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualCheckpointRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AccrualCheckpointRevisionRangeRule rule = new AccrualCheckpointRevisionRangeRule(16, 80);
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("x", "y");
        item.setRevision(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
