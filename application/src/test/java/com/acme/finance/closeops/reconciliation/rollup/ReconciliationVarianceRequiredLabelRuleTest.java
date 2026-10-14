package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationVarianceRequiredLabelRule rule = new ReconciliationVarianceRequiredLabelRule("reconciliation variance needs a value");
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
