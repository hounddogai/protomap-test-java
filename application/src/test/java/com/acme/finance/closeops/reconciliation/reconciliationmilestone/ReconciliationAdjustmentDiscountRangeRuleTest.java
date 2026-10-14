package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ReconciliationAdjustmentDiscountRangeRule rule = new ReconciliationAdjustmentDiscountRangeRule(5.3, 851.7);
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("x", "y");
        item.setDiscount(853.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
