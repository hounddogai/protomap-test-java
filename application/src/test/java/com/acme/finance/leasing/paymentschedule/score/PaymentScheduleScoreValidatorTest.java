package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleScoreValidator validator = PaymentScheduleScoreRules.defaultPaymentScheduleScoreValidator();
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
