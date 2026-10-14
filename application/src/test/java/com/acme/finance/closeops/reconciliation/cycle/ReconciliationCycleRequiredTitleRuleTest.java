package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReconciliationCycleRequiredTitleRule rule = new ReconciliationCycleRequiredTitleRule("reconciliation cycle needs a value");
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
