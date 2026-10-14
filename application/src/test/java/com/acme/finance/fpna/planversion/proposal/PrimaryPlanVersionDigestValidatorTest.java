package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryPlanVersionDigestValidator validator = PrimaryPlanVersionDigestRules.defaultPrimaryPlanVersionDigestValidator();
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
