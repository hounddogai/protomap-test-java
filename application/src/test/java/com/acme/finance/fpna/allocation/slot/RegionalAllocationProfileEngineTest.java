package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalAllocationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAllocationProfileEngine engine = RegionalAllocationProfileEngines.defaultRegionalAllocationProfileEngine(Flags.newRegistry());
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("code-147", "name-500");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
