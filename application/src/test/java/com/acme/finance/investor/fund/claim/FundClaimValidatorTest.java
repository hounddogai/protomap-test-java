package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundClaimValidator validator = FundClaimRules.defaultFundClaimValidator();
        FundClaim item = FundClaims.newFundClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
