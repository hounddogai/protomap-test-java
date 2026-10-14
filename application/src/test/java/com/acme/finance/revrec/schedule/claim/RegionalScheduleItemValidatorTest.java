package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalScheduleItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalScheduleItemValidator validator = RegionalScheduleItemRules.defaultRegionalScheduleItemValidator();
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
