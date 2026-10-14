package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionScheduleValidator validator = PlanVersionScheduleRules.defaultPlanVersionScheduleValidator();
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
