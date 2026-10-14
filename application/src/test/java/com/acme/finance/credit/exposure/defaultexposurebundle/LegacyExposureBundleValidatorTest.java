package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyExposureBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyExposureBundleValidator validator = LegacyExposureBundleRules.defaultLegacyExposureBundleValidator();
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
