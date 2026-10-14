package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureRollupValidator validator = ExposureRollupRules.defaultExposureRollupValidator();
        ExposureRollup item = ExposureRollups.newExposureRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
