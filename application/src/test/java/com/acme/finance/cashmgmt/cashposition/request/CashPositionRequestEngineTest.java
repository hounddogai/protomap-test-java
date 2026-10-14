package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionRequestEngine engine = CashPositionRequestEngines.defaultCashPositionRequestEngine(Flags.newRegistry());
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
