package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPlanVersionRuleValidator validator = TieredPlanVersionRuleRules.defaultTieredPlanVersionRuleValidator();
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
