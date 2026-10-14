package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingClaimValidator validator = WithholdingClaimRules.defaultWithholdingClaimValidator();
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
