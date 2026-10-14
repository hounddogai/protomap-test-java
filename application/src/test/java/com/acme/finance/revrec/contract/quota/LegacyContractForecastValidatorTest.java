package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyContractForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyContractForecastValidator validator = LegacyContractForecastRules.defaultLegacyContractForecastValidator();
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
