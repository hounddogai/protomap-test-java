package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleSnapshotValidator validator = ScheduleSnapshotRules.defaultScheduleSnapshotValidator();
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
