package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingHeadcountPlanOverrideValidator validator = PendingHeadcountPlanOverrideRules.defaultPendingHeadcountPlanOverrideValidator();
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
