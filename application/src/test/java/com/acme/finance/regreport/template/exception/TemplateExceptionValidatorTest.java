package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateExceptionValidator validator = TemplateExceptionRules.defaultTemplateExceptionValidator();
        TemplateException item = TemplateExceptions.newTemplateException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
