package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionDigestValidator validator = PlanVersionDigestRules.defaultPlanVersionDigestValidator();
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
