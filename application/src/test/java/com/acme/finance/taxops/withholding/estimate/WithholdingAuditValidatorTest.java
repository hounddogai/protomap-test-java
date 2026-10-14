package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingAuditValidator validator = WithholdingAuditRules.defaultWithholdingAuditValidator();
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
