package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LegacyReconciliationAuditVersionRangeRule rule = new LegacyReconciliationAuditVersionRangeRule(3600, 3600);
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
