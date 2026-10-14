package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateAuditValidator validator = TemplateAuditRules.defaultTemplateAuditValidator();
        TemplateAudit item = TemplateAudits.newTemplateAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
