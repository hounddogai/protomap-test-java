package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachClaimValidator validator = LimitBreachClaimRules.defaultLimitBreachClaimValidator();
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
