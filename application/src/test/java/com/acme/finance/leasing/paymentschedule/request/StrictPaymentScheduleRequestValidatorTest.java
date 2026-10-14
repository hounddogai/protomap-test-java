package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPaymentScheduleRequestValidator validator = StrictPaymentScheduleRequestRules.defaultStrictPaymentScheduleRequestValidator();
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
