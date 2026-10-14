package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCycleRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ReconciliationCycleRequiredContactEmailRule rule = new ReconciliationCycleRequiredContactEmailRule("reconciliation cycle needs this field");
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
