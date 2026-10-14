package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalSubmissionBatchEngine engine = SeasonalSubmissionBatchEngines.defaultSeasonalSubmissionBatchEngine(Flags.newRegistry());
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("code-563", "title-276");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
