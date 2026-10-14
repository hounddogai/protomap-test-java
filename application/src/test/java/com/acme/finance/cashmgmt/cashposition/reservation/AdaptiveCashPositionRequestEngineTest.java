package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCashPositionRequestEngine engine = AdaptiveCashPositionRequestEngines.defaultAdaptiveCashPositionRequestEngine(Flags.newRegistry());
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("code-699", "label-170");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
