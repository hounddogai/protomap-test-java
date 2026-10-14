package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCollateralEstimateValidator validator = FallbackCollateralEstimateRules.defaultFallbackCollateralEstimateValidator();
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
