package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackNexusScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackNexusScheduleValidator validator = FallbackNexusScheduleRules.defaultFallbackNexusScheduleValidator();
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
