package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ManualReconciliationBaselineChecksumLengthRule rule = new ManualReconciliationBaselineChecksumLengthRule(3600);
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("x", "y");
        item.setChecksum("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
