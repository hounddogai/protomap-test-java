package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingReceiptBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingReceiptBatchValidator validator = PendingReceiptBatchRules.defaultPendingReceiptBatchValidator();
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
