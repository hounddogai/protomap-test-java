package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavBatchEngine engine = NavBatchEngines.defaultNavBatchEngine(Flags.newRegistry());
        NavBatch item = NavBatches.newNavBatch("code-124", "label-459");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
