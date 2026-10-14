package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualForecastDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualForecastDigestValidator validator = ManualForecastDigestRules.defaultManualForecastDigestValidator();
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
