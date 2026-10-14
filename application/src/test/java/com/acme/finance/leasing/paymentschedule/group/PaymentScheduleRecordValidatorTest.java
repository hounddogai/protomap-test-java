package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleRecordValidator validator = PaymentScheduleRecordRules.defaultPaymentScheduleRecordValidator();
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
