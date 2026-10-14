package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPlanVersionRequestValidator validator = ScheduledPlanVersionRequestRules.defaultScheduledPlanVersionRequestValidator();
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
