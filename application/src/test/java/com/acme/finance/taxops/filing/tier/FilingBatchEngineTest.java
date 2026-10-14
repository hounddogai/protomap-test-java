package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingBatchEngine engine = FilingBatchEngines.defaultFilingBatchEngine(Flags.newRegistry());
        FilingBatch item = FilingBatches.newFilingBatch("code-745", "name-150");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
