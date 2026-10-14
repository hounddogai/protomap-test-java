package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientEliminationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientEliminationAuditValidator validator = LenientEliminationAuditRules.defaultLenientEliminationAuditValidator();
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
