package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        LegacyReconciliationAuditChannelLengthRule rule = new LegacyReconciliationAuditChannelLengthRule(64);
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
