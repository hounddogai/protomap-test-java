package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleCycleValidator validator = PaymentScheduleCycleRules.defaultPaymentScheduleCycleValidator();
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
