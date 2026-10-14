package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualSubmissionRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualSubmissionRecordEngine engine = ManualSubmissionRecordEngines.defaultManualSubmissionRecordEngine(Flags.newRegistry());
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
