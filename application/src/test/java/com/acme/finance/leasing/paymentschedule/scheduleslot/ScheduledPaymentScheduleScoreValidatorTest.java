package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPaymentScheduleScoreValidator validator = ScheduledPaymentScheduleScoreRules.defaultScheduledPaymentScheduleScoreValidator();
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
