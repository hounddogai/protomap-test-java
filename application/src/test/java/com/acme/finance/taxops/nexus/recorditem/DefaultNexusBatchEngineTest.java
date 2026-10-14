package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultNexusBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultNexusBatchEngine engine = DefaultNexusBatchEngines.defaultDefaultNexusBatchEngine(Flags.newRegistry());
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
