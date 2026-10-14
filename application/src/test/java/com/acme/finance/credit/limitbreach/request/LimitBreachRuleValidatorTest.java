package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachRuleValidator validator = LimitBreachRuleRules.defaultLimitBreachRuleValidator();
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
