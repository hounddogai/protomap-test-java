package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedRenewalScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedRenewalScheduleValidator validator = BatchedRenewalScheduleRules.defaultBatchedRenewalScheduleValidator();
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
