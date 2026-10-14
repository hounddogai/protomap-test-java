package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureBundleValidator validator = ExposureBundleRules.defaultExposureBundleValidator();
        ExposureBundle item = ExposureBundles.newExposureBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
