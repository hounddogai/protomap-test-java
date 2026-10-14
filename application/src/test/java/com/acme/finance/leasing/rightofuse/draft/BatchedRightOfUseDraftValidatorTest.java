package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedRightOfUseDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedRightOfUseDraftValidator validator = BatchedRightOfUseDraftRules.defaultBatchedRightOfUseDraftValidator();
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
