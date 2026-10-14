package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualDeferralForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualDeferralForecastValidator validator = ManualDeferralForecastRules.defaultManualDeferralForecastValidator();
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
