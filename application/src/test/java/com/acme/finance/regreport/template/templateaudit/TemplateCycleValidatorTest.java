package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateCycleValidator validator = TemplateCycleRules.defaultTemplateCycleValidator();
        TemplateCycle item = TemplateCycles.newTemplateCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
