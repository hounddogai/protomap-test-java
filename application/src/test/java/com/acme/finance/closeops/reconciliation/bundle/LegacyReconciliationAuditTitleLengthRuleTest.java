package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyReconciliationAuditTitleLengthRule rule = new LegacyReconciliationAuditTitleLengthRule(120);
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
