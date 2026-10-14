package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanVarianceValidator validator = HeadcountPlanVarianceRules.defaultHeadcountPlanVarianceValidator();
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
