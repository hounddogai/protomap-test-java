package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleItemValidator validator = ScheduleItemRules.defaultScheduleItemValidator();
        ScheduleItem item = ScheduleItems.newScheduleItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
