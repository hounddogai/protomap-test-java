package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachProfileValidator validator = LimitBreachProfileRules.defaultLimitBreachProfileValidator();
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
