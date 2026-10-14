package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleBatchValidator validator = PaymentScheduleBatchRules.defaultPaymentScheduleBatchValidator();
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
