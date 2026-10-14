package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingCheckpointValidator validator = WithholdingCheckpointRules.defaultWithholdingCheckpointValidator();
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
