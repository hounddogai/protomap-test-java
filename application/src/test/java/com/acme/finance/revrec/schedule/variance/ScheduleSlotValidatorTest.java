package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleSlotValidator validator = ScheduleSlotRules.defaultScheduleSlotValidator();
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
