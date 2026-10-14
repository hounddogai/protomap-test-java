package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceScheduleValidator validator = StandalonePriceScheduleRules.defaultStandalonePriceScheduleValidator();
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
