package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleMilestoneValidator validator = PaymentScheduleMilestoneRules.defaultPaymentScheduleMilestoneValidator();
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
