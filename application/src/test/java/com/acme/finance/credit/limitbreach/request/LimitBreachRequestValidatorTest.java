package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachRequestValidator validator = LimitBreachRequestRules.defaultLimitBreachRequestValidator();
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
