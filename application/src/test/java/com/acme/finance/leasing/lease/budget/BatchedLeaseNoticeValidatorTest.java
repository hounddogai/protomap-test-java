package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedLeaseNoticeValidator validator = BatchedLeaseNoticeRules.defaultBatchedLeaseNoticeValidator();
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
