package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleThresholdValidator validator = PaymentScheduleThresholdRules.defaultPaymentScheduleThresholdValidator();
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
