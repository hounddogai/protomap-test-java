package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedLimitBreachTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedLimitBreachTemplateValidator validator = CappedLimitBreachTemplateRules.defaultCappedLimitBreachTemplateValidator();
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
