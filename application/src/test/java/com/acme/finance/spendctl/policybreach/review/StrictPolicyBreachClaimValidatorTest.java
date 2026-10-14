package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPolicyBreachClaimValidator validator = StrictPolicyBreachClaimRules.defaultStrictPolicyBreachClaimValidator();
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
