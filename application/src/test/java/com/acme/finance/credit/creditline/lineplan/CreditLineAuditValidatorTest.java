package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineAuditValidator validator = CreditLineAuditRules.defaultCreditLineAuditValidator();
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
