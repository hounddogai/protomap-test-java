package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReconciliationCheckpointLabelLengthRule rule = new ReconciliationCheckpointLabelLengthRule(1000);
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
