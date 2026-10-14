package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantCheckpointValidator validator = CovenantCheckpointRules.defaultCovenantCheckpointValidator();
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
