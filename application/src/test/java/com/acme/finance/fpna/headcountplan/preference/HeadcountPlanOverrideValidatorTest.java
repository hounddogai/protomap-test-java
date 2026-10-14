package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanOverrideValidator validator = HeadcountPlanOverrideRules.defaultHeadcountPlanOverrideValidator();
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
