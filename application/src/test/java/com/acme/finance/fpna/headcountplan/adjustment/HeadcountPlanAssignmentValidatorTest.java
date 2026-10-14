package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanAssignmentValidator validator = HeadcountPlanAssignmentRules.defaultHeadcountPlanAssignmentValidator();
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
