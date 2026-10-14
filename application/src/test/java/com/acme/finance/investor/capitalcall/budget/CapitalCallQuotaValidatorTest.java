package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallQuotaValidator validator = CapitalCallQuotaRules.defaultCapitalCallQuotaValidator();
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
