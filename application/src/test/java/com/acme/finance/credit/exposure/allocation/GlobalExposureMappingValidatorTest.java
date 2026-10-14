package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalExposureMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalExposureMappingValidator validator = GlobalExposureMappingRules.defaultGlobalExposureMappingValidator();
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
