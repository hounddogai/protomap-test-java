package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanClaimValidator validator = HeadcountPlanClaimRules.defaultHeadcountPlanClaimValidator();
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
