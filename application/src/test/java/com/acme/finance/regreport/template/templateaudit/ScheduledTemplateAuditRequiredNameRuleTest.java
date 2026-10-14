package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledTemplateAuditRequiredNameRule rule = new ScheduledTemplateAuditRequiredNameRule("scheduled template audit needs a value");
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
