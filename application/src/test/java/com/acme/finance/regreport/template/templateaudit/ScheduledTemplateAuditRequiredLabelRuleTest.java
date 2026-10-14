package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledTemplateAuditRequiredLabelRule rule = new ScheduledTemplateAuditRequiredLabelRule("scheduled template audit needs an entry");
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
