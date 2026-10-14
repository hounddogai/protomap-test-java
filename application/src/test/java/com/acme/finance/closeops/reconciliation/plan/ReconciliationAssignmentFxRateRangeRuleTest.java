package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAssignmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ReconciliationAssignmentFxRateRangeRule rule = new ReconciliationAssignmentFxRateRangeRule(9.3, 4278.5);
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("x", "y");
        item.setFxRate(4280.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
