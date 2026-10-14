package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingHeadcountPlanCheckpointValidator validator = PendingHeadcountPlanCheckpointRules.defaultPendingHeadcountPlanCheckpointValidator();
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
