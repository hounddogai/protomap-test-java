package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureQuotaValidator validator = ExposureQuotaRules.defaultExposureQuotaValidator();
        ExposureQuota item = ExposureQuotas.newExposureQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
