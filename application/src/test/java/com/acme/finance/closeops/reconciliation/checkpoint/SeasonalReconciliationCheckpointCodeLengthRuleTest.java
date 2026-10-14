package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalReconciliationCheckpointCodeLengthRule rule = new SeasonalReconciliationCheckpointCodeLengthRule(3600);
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
