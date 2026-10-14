package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateAuditCodeLengthRule rule = new TemplateAuditCodeLengthRule(64);
        TemplateAudit item = TemplateAudits.newTemplateAudit("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
