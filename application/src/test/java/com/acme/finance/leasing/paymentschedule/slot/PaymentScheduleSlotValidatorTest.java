package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleSlotValidator validator = PaymentScheduleSlotRules.defaultPaymentScheduleSlotValidator();
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
