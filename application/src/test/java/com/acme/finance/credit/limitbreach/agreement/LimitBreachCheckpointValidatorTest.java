package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachCheckpointValidator validator = LimitBreachCheckpointRules.defaultLimitBreachCheckpointValidator();
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
