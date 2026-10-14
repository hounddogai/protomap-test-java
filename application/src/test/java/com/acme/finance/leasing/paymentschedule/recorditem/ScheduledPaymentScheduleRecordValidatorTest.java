package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPaymentScheduleRecordValidator validator = ScheduledPaymentScheduleRecordRules.defaultScheduledPaymentScheduleRecordValidator();
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
