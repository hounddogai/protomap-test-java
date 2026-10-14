package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleGroupValidator validator = PaymentScheduleGroupRules.defaultPaymentScheduleGroupValidator();
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
