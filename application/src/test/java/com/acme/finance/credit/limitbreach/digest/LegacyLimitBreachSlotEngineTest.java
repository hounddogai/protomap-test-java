package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyLimitBreachSlotEngine engine = LegacyLimitBreachSlotEngines.defaultLegacyLimitBreachSlotEngine(Flags.newRegistry());
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("code-180", "name-666");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
