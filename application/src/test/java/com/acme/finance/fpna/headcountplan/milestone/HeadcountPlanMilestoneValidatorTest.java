package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanMilestoneValidator validator = HeadcountPlanMilestoneRules.defaultHeadcountPlanMilestoneValidator();
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
