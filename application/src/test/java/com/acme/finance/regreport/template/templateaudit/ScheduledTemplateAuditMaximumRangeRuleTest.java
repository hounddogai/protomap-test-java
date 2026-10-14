package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ScheduledTemplateAuditMaximumRangeRule rule = new ScheduledTemplateAuditMaximumRangeRule(6.8, 1916.1);
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("x", "y");
        item.setMaximum(1917.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
