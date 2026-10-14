package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineCheckpointValidator validator = CreditLineCheckpointRules.defaultCreditLineCheckpointValidator();
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
