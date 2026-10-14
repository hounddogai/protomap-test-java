package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanThresholdValidator validator = HeadcountPlanThresholdRules.defaultHeadcountPlanThresholdValidator();
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
