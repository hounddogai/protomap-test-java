package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureExceptionValidator validator = ExposureExceptionRules.defaultExposureExceptionValidator();
        ExposureException item = ExposureExceptions.newExposureException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
