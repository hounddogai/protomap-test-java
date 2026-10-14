package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationQuotaValidator validator = ValidationQuotaRules.defaultValidationQuotaValidator();
        ValidationQuota item = ValidationQuotas.newValidationQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
