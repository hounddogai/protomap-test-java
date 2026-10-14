package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualReconciliationBaselineCodeLengthRule rule = new ManualReconciliationBaselineCodeLengthRule(32);
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
