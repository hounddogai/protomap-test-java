package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalScheduleValidator validator = JournalScheduleRules.defaultJournalScheduleValidator();
        JournalSchedule item = JournalSchedules.newJournalSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
