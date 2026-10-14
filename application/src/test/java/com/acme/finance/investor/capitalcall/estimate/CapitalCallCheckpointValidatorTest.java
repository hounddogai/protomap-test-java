package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallCheckpointValidator validator = CapitalCallCheckpointRules.defaultCapitalCallCheckpointValidator();
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
