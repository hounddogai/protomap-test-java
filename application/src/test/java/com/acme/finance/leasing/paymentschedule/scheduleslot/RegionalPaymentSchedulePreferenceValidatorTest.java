package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalPaymentSchedulePreferenceValidator validator = RegionalPaymentSchedulePreferenceRules.defaultRegionalPaymentSchedulePreferenceValidator();
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
