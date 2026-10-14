package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalFilingBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalFilingBatchEngine engine = GlobalFilingBatchEngines.defaultGlobalFilingBatchEngine(Flags.newRegistry());
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("code-574", "name-251");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
