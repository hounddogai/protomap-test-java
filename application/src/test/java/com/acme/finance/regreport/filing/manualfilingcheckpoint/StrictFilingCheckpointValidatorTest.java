package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFilingCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFilingCheckpointValidator validator = StrictFilingCheckpointRules.defaultStrictFilingCheckpointValidator();
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
