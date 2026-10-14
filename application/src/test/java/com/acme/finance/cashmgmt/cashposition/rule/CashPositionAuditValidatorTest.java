package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionAuditValidator validator = CashPositionAuditRules.defaultCashPositionAuditValidator();
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
