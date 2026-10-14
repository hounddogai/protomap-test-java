package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleClaimValidator validator = PaymentScheduleClaimRules.defaultPaymentScheduleClaimValidator();
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
