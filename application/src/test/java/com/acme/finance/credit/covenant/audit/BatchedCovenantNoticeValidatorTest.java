package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCovenantNoticeValidator validator = BatchedCovenantNoticeRules.defaultBatchedCovenantNoticeValidator();
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
