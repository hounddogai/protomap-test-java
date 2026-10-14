package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionSlotEngine engine = CashPositionSlotEngines.defaultCashPositionSlotEngine();
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("code-257", "title-36");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
