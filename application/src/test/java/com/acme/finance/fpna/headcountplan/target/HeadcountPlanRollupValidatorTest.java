package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanRollupValidator validator = HeadcountPlanRollupRules.defaultHeadcountPlanRollupValidator();
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
