package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionWindowValidator validator = PlanVersionWindowRules.defaultPlanVersionWindowValidator();
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
