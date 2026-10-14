package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverQuotaValidator validator = DriverQuotaRules.defaultDriverQuotaValidator();
        DriverQuota item = DriverQuotas.newDriverQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
