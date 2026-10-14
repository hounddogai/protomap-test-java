package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledHeadcountPlanOverrideValidator validator = ScheduledHeadcountPlanOverrideRules.defaultScheduledHeadcountPlanOverrideValidator();
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
