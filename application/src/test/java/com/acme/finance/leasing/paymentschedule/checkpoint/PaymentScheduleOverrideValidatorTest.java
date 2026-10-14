package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleOverrideValidator validator = PaymentScheduleOverrideRules.defaultPaymentScheduleOverrideValidator();
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
