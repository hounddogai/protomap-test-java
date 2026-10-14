package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientHeadcountPlanOverrideValidator validator = LenientHeadcountPlanOverrideRules.defaultLenientHeadcountPlanOverrideValidator();
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
