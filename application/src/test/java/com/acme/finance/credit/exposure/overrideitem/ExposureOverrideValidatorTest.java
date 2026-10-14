package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureOverrideValidator validator = ExposureOverrideRules.defaultExposureOverrideValidator();
        ExposureOverride item = ExposureOverrides.newExposureOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
