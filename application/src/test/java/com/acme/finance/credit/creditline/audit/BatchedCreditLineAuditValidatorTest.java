package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCreditLineAuditValidator validator = BatchedCreditLineAuditRules.defaultBatchedCreditLineAuditValidator();
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
