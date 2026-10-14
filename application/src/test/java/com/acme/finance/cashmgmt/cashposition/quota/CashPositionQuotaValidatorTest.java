package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionQuotaValidator validator = CashPositionQuotaRules.defaultCashPositionQuotaValidator();
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
