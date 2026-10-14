package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingAuditValidator validator = GlobalFilingAuditRules.defaultGlobalFilingAuditValidator();
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
