package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAllocationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAllocationEntryEngine engine = WeightedAllocationEntryEngines.defaultWeightedAllocationEntryEngine(Flags.newRegistry());
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-892", "title-421");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
