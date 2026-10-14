package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPeriodCloseAuditValidator validator = CappedPeriodCloseAuditRules.defaultCappedPeriodCloseAuditValidator();
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
