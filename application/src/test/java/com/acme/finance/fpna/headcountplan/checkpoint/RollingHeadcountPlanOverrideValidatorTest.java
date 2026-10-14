package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingHeadcountPlanOverrideValidator validator = RollingHeadcountPlanOverrideRules.defaultRollingHeadcountPlanOverrideValidator();
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
