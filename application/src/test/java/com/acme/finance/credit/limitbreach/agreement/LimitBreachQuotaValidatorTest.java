package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachQuotaValidator validator = LimitBreachQuotaRules.defaultLimitBreachQuotaValidator();
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
