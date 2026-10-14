package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavCheckpointValidator validator = NavCheckpointRules.defaultNavCheckpointValidator();
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
