package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyReconciliationAuditRequiredTitleRule rule = new LegacyReconciliationAuditRequiredTitleRule("legacy reconciliation audit needs a value");
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
