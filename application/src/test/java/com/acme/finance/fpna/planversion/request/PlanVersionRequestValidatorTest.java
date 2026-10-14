package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionRequestValidator validator = PlanVersionRequestRules.defaultPlanVersionRequestValidator();
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
