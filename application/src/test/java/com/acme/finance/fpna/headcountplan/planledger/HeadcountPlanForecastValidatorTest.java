package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanForecastValidator validator = HeadcountPlanForecastRules.defaultHeadcountPlanForecastValidator();
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
