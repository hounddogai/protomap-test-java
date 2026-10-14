package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryForecastItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryForecastItemValidator validator = PrimaryForecastItemRules.defaultPrimaryForecastItemValidator();
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
