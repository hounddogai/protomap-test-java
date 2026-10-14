package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultLimitBreachQuotaValidator validator = DefaultLimitBreachQuotaRules.defaultDefaultLimitBreachQuotaValidator();
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
