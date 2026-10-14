package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAuditCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        GlobalFilingAuditCategoryLengthRule rule = new GlobalFilingAuditCategoryLengthRule(3600);
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
