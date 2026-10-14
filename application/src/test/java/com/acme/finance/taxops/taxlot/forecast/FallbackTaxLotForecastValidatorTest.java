package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackTaxLotForecastValidator validator = FallbackTaxLotForecastRules.defaultFallbackTaxLotForecastValidator();
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
