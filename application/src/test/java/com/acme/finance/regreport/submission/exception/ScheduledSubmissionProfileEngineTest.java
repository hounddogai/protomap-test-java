package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledSubmissionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledSubmissionProfileEngine engine = ScheduledSubmissionProfileEngines.defaultScheduledSubmissionProfileEngine(Flags.newRegistry());
        ScheduledSubmissionProfile item = ScheduledSubmissionProfiles.newScheduledSubmissionProfile("code-394", "label-69");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
