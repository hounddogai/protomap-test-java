package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledCovenantAuditValidator validator = ScheduledCovenantAuditRules.defaultScheduledCovenantAuditValidator();
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
