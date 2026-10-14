package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceAllocationEngine engine = StandalonePriceAllocationEngines.defaultStandalonePriceAllocationEngine(Flags.newRegistry());
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("code-821", "label-380");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
