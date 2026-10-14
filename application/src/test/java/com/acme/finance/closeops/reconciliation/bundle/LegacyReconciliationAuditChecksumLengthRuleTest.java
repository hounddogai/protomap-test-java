package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LegacyReconciliationAuditChecksumLengthRule rule = new LegacyReconciliationAuditChecksumLengthRule(3600);
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("x", "y");
        item.setChecksum("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
