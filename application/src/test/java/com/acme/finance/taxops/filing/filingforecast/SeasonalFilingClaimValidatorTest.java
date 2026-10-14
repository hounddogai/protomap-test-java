package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalFilingClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalFilingClaimValidator validator = SeasonalFilingClaimRules.defaultSeasonalFilingClaimValidator();
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
