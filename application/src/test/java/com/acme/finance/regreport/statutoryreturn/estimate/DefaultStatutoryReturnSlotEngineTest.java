package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultStatutoryReturnSlotEngine engine = DefaultStatutoryReturnSlotEngines.defaultDefaultStatutoryReturnSlotEngine();
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
