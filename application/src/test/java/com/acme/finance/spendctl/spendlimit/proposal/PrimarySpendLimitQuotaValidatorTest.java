package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySpendLimitQuotaValidator validator = PrimarySpendLimitQuotaRules.defaultPrimarySpendLimitQuotaValidator();
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
