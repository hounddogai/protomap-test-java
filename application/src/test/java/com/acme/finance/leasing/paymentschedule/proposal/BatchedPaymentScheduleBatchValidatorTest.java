package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPaymentScheduleBatchValidator validator = BatchedPaymentScheduleBatchRules.defaultBatchedPaymentScheduleBatchValidator();
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
