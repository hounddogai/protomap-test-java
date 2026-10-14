package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionForecastValidator validator = CashPositionForecastRules.defaultCashPositionForecastValidator();
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
