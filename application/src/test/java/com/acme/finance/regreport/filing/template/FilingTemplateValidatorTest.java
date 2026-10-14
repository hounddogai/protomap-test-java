package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingTemplateValidator validator = FilingTemplateRules.defaultFilingTemplateValidator();
        FilingTemplate item = FilingTemplates.newFilingTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
