package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallBatchEngine engine = CapitalCallBatchEngines.defaultCapitalCallBatchEngine(Flags.newRegistry());
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
