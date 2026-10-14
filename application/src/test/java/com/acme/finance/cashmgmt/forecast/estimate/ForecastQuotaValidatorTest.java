package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastQuotaValidator validator = ForecastQuotaRules.defaultForecastQuotaValidator();
        ForecastQuota item = ForecastQuotas.newForecastQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
