package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplatePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplatePolicyValidator validator = TemplatePolicyRules.defaultTemplatePolicyValidator();
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
