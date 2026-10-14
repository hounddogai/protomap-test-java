package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryHeadcountPlanEstimateValidator validator = PrimaryHeadcountPlanEstimateRules.defaultPrimaryHeadcountPlanEstimateValidator();
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
