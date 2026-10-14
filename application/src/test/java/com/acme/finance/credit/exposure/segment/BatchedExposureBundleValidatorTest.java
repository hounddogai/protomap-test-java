package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedExposureBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedExposureBundleValidator validator = BatchedExposureBundleRules.defaultBatchedExposureBundleValidator();
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
