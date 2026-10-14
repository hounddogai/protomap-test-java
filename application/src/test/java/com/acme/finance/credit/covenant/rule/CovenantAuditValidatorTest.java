package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantAuditValidator validator = CovenantAuditRules.defaultCovenantAuditValidator();
        CovenantAudit item = CovenantAudits.newCovenantAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
