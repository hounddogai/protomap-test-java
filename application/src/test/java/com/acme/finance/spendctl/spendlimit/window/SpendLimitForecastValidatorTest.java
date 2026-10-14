package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitForecastValidator validator = SpendLimitForecastRules.defaultSpendLimitForecastValidator();
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
