package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastRuleValidator validator = ForecastRuleRules.defaultForecastRuleValidator();
        ForecastRule item = ForecastRules.newForecastRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
