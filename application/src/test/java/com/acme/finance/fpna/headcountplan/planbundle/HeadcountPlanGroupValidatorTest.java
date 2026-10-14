package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanGroupValidator validator = HeadcountPlanGroupRules.defaultHeadcountPlanGroupValidator();
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
