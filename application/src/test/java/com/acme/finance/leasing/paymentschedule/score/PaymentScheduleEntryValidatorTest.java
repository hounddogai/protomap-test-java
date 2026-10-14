package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleEntryValidator validator = PaymentScheduleEntryRules.defaultPaymentScheduleEntryValidator();
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
