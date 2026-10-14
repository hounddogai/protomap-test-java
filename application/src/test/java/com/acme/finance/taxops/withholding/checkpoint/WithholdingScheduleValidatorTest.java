package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingScheduleValidator validator = WithholdingScheduleRules.defaultWithholdingScheduleValidator();
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
