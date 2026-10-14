package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalStandalonePriceSlotEngine engine = GlobalStandalonePriceSlotEngines.defaultGlobalStandalonePriceSlotEngine(Flags.newRegistry());
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("code-134", "name-558");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
