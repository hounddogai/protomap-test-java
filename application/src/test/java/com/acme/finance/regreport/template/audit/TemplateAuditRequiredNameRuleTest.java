package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAuditRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateAuditRequiredNameRule rule = new TemplateAuditRequiredNameRule("template audit needs a value");
        TemplateAudit item = TemplateAudits.newTemplateAudit("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
