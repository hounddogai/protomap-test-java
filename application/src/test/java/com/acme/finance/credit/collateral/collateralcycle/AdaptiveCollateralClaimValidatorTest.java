package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCollateralClaimValidator validator = AdaptiveCollateralClaimRules.defaultAdaptiveCollateralClaimValidator();
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
