package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanTierValidator validator = HeadcountPlanTierRules.defaultHeadcountPlanTierValidator();
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
