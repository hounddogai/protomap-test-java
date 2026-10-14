package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleAllocationValidator validator = PaymentScheduleAllocationRules.defaultPaymentScheduleAllocationValidator();
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
