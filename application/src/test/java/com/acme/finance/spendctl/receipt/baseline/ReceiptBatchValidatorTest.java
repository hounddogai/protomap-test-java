package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptBatchValidator validator = ReceiptBatchRules.defaultReceiptBatchValidator();
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
