package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationGroupSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ReconciliationGroupSequenceRangeRule rule = new ReconciliationGroupSequenceRangeRule(32, 86400);
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
