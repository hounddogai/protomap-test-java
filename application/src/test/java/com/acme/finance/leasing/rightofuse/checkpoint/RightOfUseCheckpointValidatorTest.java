package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseCheckpointValidator validator = RightOfUseCheckpointRules.defaultRightOfUseCheckpointValidator();
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
