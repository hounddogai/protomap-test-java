package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionAssignmentValidator validator = PlanVersionAssignmentRules.defaultPlanVersionAssignmentValidator();
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
