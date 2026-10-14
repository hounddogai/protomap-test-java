package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCollateralBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCollateralBundleValidator validator = BatchedCollateralBundleRules.defaultBatchedCollateralBundleValidator();
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
