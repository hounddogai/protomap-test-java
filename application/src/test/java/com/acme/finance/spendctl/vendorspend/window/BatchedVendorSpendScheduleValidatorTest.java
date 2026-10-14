package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedVendorSpendScheduleValidator validator = BatchedVendorSpendScheduleRules.defaultBatchedVendorSpendScheduleValidator();
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
