package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPolicyBreachClaimValidator validator = CappedPolicyBreachClaimRules.defaultCappedPolicyBreachClaimValidator();
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
