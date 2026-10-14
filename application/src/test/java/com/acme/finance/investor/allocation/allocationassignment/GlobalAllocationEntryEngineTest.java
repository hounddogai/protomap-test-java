package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalAllocationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalAllocationEntryEngine engine = GlobalAllocationEntryEngines.defaultGlobalAllocationEntryEngine(Flags.newRegistry());
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("code-947", "name-612");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
