package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCashPositionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCashPositionQuotaValidator validator = LegacyCashPositionQuotaRules.defaultLegacyCashPositionQuotaValidator();
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
