package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationScoreRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationScoreRequiredLabelRule rule = new ReconciliationScoreRequiredLabelRule("reconciliation score needs an entry");
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
