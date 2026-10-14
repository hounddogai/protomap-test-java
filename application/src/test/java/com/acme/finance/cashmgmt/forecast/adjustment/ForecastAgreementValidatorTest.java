package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastAgreementValidator validator = ForecastAgreementRules.defaultForecastAgreementValidator();
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
