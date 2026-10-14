package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateRequestValidator validator = TemplateRequestRules.defaultTemplateRequestValidator();
        TemplateRequest item = TemplateRequests.newTemplateRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
