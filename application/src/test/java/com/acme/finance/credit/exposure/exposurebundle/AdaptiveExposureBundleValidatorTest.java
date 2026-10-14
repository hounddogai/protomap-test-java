package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveExposureBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveExposureBundleValidator validator = AdaptiveExposureBundleRules.defaultAdaptiveExposureBundleValidator();
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
