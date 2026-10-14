package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverAllocationEngine engine = DriverAllocationEngines.defaultDriverAllocationEngine(Flags.newRegistry());
        DriverAllocation item = DriverAllocations.newDriverAllocation("code-356", "name-213");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
