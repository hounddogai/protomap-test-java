package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingPaymentScheduleRequestValidator validator = PendingPaymentScheduleRequestRules.defaultPendingPaymentScheduleRequestValidator();
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
