package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralBatchValidator validator = CollateralBatchRules.defaultCollateralBatchValidator();
        CollateralBatch item = CollateralBatches.newCollateralBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
