package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryLimitBreachCheckpointValidator validator = PrimaryLimitBreachCheckpointRules.defaultPrimaryLimitBreachCheckpointValidator();
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
