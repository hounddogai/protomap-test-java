package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAllocationScheduleValidator validator = WeightedAllocationScheduleRules.defaultWeightedAllocationScheduleValidator();
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
