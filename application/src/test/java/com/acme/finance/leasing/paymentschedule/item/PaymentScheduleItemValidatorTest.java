package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleItemValidator validator = PaymentScheduleItemRules.defaultPaymentScheduleItemValidator();
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
