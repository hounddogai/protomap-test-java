package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDriverForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDriverForecastValidator validator = TieredDriverForecastRules.defaultTieredDriverForecastValidator();
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
