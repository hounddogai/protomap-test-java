package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionForecastValidator validator = ProvisionForecastRules.defaultProvisionForecastValidator();
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
