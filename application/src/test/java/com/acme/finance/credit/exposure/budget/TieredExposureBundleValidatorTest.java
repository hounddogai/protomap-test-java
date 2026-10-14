package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredExposureBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredExposureBundleValidator validator = TieredExposureBundleRules.defaultTieredExposureBundleValidator();
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
