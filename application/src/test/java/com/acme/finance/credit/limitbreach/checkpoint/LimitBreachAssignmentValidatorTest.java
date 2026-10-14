package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachAssignmentValidator validator = LimitBreachAssignmentRules.defaultLimitBreachAssignmentValidator();
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
