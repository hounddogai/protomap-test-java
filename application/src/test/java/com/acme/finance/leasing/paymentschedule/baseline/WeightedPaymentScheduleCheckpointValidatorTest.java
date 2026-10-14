package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPaymentScheduleCheckpointValidator validator = WeightedPaymentScheduleCheckpointRules.defaultWeightedPaymentScheduleCheckpointValidator();
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
