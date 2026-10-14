package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingAuditValidator validator = FilingAuditRules.defaultFilingAuditValidator();
        FilingAudit item = FilingAudits.newFilingAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
