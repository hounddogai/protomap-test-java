package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationBaselineVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LenientReconciliationBaselineVersionRangeRule rule = new LenientReconciliationBaselineVersionRangeRule(3600, 86400);
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
