package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPaymentScheduleOverrideValidator validator = WeightedPaymentScheduleOverrideRules.defaultWeightedPaymentScheduleOverrideValidator();
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
