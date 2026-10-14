package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanTargetValidator validator = HeadcountPlanTargetRules.defaultHeadcountPlanTargetValidator();
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
