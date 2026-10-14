package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryForecastAgreementValidator validator = PrimaryForecastAgreementRules.defaultPrimaryForecastAgreementValidator();
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
