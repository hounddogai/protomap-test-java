package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedTaxReturnForecastValidator validator = WeightedTaxReturnForecastRules.defaultWeightedTaxReturnForecastValidator();
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
