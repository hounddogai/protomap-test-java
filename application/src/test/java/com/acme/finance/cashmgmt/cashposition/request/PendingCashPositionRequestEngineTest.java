package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingCashPositionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCashPositionRequestEngine engine = PendingCashPositionRequestEngines.defaultPendingCashPositionRequestEngine(Flags.newRegistry());
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("code-180", "name-485");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
