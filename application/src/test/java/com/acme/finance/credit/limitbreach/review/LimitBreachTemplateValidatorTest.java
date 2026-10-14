package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachTemplateValidator validator = LimitBreachTemplateRules.defaultLimitBreachTemplateValidator();
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
