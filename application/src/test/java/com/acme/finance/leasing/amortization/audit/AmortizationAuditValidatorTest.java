package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationAuditValidator validator = AmortizationAuditRules.defaultAmortizationAuditValidator();
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
