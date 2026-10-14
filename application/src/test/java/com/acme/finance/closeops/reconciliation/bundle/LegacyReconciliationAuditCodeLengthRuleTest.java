package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyReconciliationAuditCodeLengthRule rule = new LegacyReconciliationAuditCodeLengthRule(80);
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
