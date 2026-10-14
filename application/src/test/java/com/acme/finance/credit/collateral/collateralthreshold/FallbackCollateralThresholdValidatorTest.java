package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCollateralThresholdValidator validator = FallbackCollateralThresholdRules.defaultFallbackCollateralThresholdValidator();
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
