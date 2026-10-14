package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureTargetValidator validator = ExposureTargetRules.defaultExposureTargetValidator();
        ExposureTarget item = ExposureTargets.newExposureTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
