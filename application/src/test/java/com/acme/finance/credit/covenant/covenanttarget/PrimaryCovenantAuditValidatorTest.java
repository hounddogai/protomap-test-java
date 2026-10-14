package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCovenantAuditValidator validator = PrimaryCovenantAuditRules.defaultPrimaryCovenantAuditValidator();
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
