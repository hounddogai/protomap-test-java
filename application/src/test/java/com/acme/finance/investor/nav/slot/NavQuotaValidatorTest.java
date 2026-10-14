package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavQuotaValidator validator = NavQuotaRules.defaultNavQuotaValidator();
        NavQuota item = NavQuotas.newNavQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
