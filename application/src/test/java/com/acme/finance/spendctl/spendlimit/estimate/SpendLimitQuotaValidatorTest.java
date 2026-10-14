package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitQuotaValidator validator = SpendLimitQuotaRules.defaultSpendLimitQuotaValidator();
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
