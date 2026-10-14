package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalFilingAuditCodeLengthRule rule = new GlobalFilingAuditCodeLengthRule(32);
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
