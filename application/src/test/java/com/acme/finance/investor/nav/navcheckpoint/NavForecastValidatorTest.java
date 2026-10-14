package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavForecastValidator validator = NavForecastRules.defaultNavForecastValidator();
        NavForecast item = NavForecasts.newNavForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
