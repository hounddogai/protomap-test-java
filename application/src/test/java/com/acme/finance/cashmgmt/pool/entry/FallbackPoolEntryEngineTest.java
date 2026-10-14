package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPoolEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPoolEntryEngine engine = FallbackPoolEntryEngines.defaultFallbackPoolEntryEngine(Flags.newRegistry());
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("code-161", "label-302");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
