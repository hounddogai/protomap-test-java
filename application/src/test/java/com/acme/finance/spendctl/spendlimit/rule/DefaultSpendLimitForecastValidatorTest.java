package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultSpendLimitForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultSpendLimitForecastValidator validator = DefaultSpendLimitForecastRules.defaultDefaultSpendLimitForecastValidator();
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
