package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionAllocationEngine engine = PlanVersionAllocationEngines.defaultPlanVersionAllocationEngine(Flags.newRegistry());
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("code-631", "name-412");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
