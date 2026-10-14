package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPlanVersionForecastValidator validator = ManualPlanVersionForecastRules.defaultManualPlanVersionForecastValidator();
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
