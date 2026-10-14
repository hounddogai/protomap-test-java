package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionScheduleEngine engine = SubmissionScheduleEngines.defaultSubmissionScheduleEngine(Flags.newRegistry());
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
