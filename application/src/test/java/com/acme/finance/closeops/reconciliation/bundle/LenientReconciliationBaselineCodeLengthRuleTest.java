package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReconciliationBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientReconciliationBaselineCodeLengthRule rule = new LenientReconciliationBaselineCodeLengthRule(16);
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
