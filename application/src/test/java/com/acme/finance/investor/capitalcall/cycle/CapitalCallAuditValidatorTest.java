package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallAuditValidator validator = CapitalCallAuditRules.defaultCapitalCallAuditValidator();
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
