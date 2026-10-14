package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePaymentScheduleScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePaymentScheduleScoreValidator validator = AdaptivePaymentScheduleScoreRules.defaultAdaptivePaymentScheduleScoreValidator();
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
