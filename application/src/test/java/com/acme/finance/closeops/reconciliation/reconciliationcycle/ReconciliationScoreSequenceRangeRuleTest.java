package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationScoreSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ReconciliationScoreSequenceRangeRule rule = new ReconciliationScoreSequenceRangeRule(64, 1000);
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
