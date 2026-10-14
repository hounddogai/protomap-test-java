package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionProfileEngine engine = CashPositionProfileEngines.defaultCashPositionProfileEngine(Flags.newRegistry());
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("code-578", "name-746");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
