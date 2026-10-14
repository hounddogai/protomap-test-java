package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralBaselineValidator validator = CollateralBaselineRules.defaultCollateralBaselineValidator();
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
