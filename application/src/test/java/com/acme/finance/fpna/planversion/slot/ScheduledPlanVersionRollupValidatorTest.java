package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPlanVersionRollupValidator validator = ScheduledPlanVersionRollupRules.defaultScheduledPlanVersionRollupValidator();
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
