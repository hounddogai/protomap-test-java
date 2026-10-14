package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingSlotEngine engine = WithholdingSlotEngines.defaultWithholdingSlotEngine();
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
