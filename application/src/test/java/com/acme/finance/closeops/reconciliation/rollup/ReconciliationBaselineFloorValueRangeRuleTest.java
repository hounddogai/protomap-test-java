package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBaselineFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ReconciliationBaselineFloorValueRangeRule rule = new ReconciliationBaselineFloorValueRangeRule(6.0, 1245.0);
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("x", "y");
        item.setFloorValue(1246.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
