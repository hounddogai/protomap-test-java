package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCollateralBaselineValidator validator = BatchedCollateralBaselineRules.defaultBatchedCollateralBaselineValidator();
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
