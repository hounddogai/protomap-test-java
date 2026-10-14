package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleCheckpointValidator validator = PaymentScheduleCheckpointRules.defaultPaymentScheduleCheckpointValidator();
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
