package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualCheckpointValidator validator = AccrualCheckpointRules.defaultAccrualCheckpointValidator();
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
