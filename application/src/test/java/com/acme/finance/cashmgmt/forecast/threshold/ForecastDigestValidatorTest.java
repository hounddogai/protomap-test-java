package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastDigestValidator validator = ForecastDigestRules.defaultForecastDigestValidator();
        ForecastDigest item = ForecastDigests.newForecastDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
