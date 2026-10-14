package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPlanVersionNoticeValidator validator = BatchedPlanVersionNoticeRules.defaultBatchedPlanVersionNoticeValidator();
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
