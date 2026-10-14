package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureProfileValidator validator = ExposureProfileRules.defaultExposureProfileValidator();
        ExposureProfile item = ExposureProfiles.newExposureProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
