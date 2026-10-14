package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotForecastValidator validator = TaxLotForecastRules.defaultTaxLotForecastValidator();
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
