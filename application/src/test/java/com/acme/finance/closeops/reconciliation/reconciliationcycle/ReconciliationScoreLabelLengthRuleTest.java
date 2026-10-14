package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReconciliationScoreLabelLengthRule rule = new ReconciliationScoreLabelLengthRule(120);
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
