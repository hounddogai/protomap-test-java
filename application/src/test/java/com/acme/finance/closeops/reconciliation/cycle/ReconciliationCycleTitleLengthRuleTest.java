package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ReconciliationCycleTitleLengthRule rule = new ReconciliationCycleTitleLengthRule(1000);
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
