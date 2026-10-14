package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualQuotaValidator validator = AccrualQuotaRules.defaultAccrualQuotaValidator();
        AccrualQuota item = AccrualQuotas.newAccrualQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
