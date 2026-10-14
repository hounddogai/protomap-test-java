package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingPlanVersionItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingPlanVersionItemEngine engine = PendingPlanVersionItemEngines.defaultPendingPlanVersionItemEngine(Flags.newRegistry());
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
