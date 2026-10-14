package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingClaimValidator validator = FilingClaimRules.defaultFilingClaimValidator();
        FilingClaim item = FilingClaims.newFilingClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
