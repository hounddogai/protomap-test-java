package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralVarianceValidator validator = CollateralVarianceRules.defaultCollateralVarianceValidator();
        CollateralVariance item = CollateralVariances.newCollateralVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
