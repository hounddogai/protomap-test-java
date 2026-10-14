package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ManualReconciliationBaselineMarginRangeRule rule = new ManualReconciliationBaselineMarginRangeRule(0.6, 1261.3);
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("x", "y");
        item.setMargin(1262.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
