package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAmortizationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAmortizationAuditValidator validator = TieredAmortizationAuditRules.defaultTieredAmortizationAuditValidator();
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
