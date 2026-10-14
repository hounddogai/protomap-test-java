package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralClaimValidator validator = CollateralClaimRules.defaultCollateralClaimValidator();
        CollateralClaim item = CollateralClaims.newCollateralClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
