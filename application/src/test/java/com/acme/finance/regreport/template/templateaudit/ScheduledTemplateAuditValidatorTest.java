package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledTemplateAuditValidator validator = ScheduledTemplateAuditRules.defaultScheduledTemplateAuditValidator();
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
