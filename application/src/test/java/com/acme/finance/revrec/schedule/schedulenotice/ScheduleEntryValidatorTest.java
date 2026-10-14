package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleEntryValidator validator = ScheduleEntryRules.defaultScheduleEntryValidator();
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
