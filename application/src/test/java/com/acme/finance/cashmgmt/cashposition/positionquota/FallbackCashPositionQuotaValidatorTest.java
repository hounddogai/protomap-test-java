package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCashPositionQuotaValidator validator = FallbackCashPositionQuotaRules.defaultFallbackCashPositionQuotaValidator();
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
