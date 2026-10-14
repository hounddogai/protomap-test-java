package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationEntryEngine engine = AllocationEntryEngines.defaultAllocationEntryEngine(Flags.newRegistry());
        AllocationEntry item = AllocationEntries.newAllocationEntry("code-580", "title-403");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
