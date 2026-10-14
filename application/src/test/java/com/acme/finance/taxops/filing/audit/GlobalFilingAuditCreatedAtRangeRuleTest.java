package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingAuditCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        GlobalFilingAuditCreatedAtRangeRule rule = new GlobalFilingAuditCreatedAtRangeRule(16, 64);
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
