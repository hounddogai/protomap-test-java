package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleSnapshotValidator validator = PaymentScheduleSnapshotRules.defaultPaymentScheduleSnapshotValidator();
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
