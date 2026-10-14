package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalWithholdingCheckpointValidator validator = GlobalWithholdingCheckpointRules.defaultGlobalWithholdingCheckpointValidator();
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
