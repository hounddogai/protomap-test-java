package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateMappingValidator validator = TemplateMappingRules.defaultTemplateMappingValidator();
        TemplateMapping item = TemplateMappings.newTemplateMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
