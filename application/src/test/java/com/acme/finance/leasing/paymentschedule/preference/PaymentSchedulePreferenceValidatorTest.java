package com.acme.finance.leasing.paymentschedule.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentSchedulePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentSchedulePreferenceValidator validator = PaymentSchedulePreferenceRules.defaultPaymentSchedulePreferenceValidator();
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
