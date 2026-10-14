package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ScheduledTemplateAuditApprovalLimitRangeRule rule = new ScheduledTemplateAuditApprovalLimitRangeRule(8.3, 3197.2);
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("x", "y");
        item.setApprovalLimit(3198.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
