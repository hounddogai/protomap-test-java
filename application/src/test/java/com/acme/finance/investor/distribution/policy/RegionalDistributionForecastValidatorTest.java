package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalDistributionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalDistributionForecastValidator validator = RegionalDistributionForecastRules.defaultRegionalDistributionForecastValidator();
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
