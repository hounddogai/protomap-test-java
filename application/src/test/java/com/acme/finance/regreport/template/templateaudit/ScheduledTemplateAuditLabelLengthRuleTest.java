package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledTemplateAuditLabelLengthRule rule = new ScheduledTemplateAuditLabelLengthRule(120);
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
