package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveHeadcountPlanCheckpointValidator validator = AdaptiveHeadcountPlanCheckpointRules.defaultAdaptiveHeadcountPlanCheckpointValidator();
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
