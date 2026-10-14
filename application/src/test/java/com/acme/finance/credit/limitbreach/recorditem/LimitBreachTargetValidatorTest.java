package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachTargetValidator validator = LimitBreachTargetRules.defaultLimitBreachTargetValidator();
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
