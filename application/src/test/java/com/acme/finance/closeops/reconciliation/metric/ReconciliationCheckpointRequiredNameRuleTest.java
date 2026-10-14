package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ReconciliationCheckpointRequiredNameRule rule = new ReconciliationCheckpointRequiredNameRule("reconciliation checkpoint needs a value");
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
