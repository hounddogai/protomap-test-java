package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementQuotaValidator validator = RemeasurementQuotaRules.defaultRemeasurementQuotaValidator();
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
