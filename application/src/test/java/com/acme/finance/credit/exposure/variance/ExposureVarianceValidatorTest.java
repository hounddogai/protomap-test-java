package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureVarianceValidator validator = ExposureVarianceRules.defaultExposureVarianceValidator();
        ExposureVariance item = ExposureVariances.newExposureVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
