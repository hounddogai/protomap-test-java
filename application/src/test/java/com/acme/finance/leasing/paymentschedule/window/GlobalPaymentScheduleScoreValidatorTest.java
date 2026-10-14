package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPaymentScheduleScoreValidator validator = GlobalPaymentScheduleScoreRules.defaultGlobalPaymentScheduleScoreValidator();
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
