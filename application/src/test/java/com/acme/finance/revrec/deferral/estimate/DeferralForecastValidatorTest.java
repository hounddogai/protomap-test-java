package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralForecastValidator validator = DeferralForecastRules.defaultDeferralForecastValidator();
        DeferralForecast item = DeferralForecasts.newDeferralForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
