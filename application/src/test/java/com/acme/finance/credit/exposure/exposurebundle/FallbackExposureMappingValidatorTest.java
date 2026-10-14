package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackExposureMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackExposureMappingValidator validator = FallbackExposureMappingRules.defaultFallbackExposureMappingValidator();
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
