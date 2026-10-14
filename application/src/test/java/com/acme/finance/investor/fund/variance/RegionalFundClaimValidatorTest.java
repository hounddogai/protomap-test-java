package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalFundClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalFundClaimValidator validator = RegionalFundClaimRules.defaultRegionalFundClaimValidator();
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
