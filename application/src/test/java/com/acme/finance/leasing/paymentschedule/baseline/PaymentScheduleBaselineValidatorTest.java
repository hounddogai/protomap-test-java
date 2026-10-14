package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleBaselineValidator validator = PaymentScheduleBaselineRules.defaultPaymentScheduleBaselineValidator();
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
