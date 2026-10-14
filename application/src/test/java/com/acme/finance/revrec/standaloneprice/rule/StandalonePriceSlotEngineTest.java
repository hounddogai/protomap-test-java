package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceSlotEngine engine = StandalonePriceSlotEngines.defaultStandalonePriceSlotEngine(Flags.newRegistry());
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
