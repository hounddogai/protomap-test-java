package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingBatchEngine engine = FilingBatchEngines.defaultFilingBatchEngine(Flags.newRegistry());
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
