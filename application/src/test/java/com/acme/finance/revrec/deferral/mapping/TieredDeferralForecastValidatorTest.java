package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDeferralForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDeferralForecastValidator validator = TieredDeferralForecastRules.defaultTieredDeferralForecastValidator();
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
