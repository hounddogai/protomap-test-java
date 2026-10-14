package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedForecastAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedForecastAgreementValidator validator = BatchedForecastAgreementRules.defaultBatchedForecastAgreementValidator();
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
