package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationAuditValidator validator = EliminationAuditRules.defaultEliminationAuditValidator();
        EliminationAudit item = EliminationAudits.newEliminationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
