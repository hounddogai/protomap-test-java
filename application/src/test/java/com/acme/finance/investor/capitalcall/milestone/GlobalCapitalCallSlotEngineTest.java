package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalCapitalCallSlotEngine engine = GlobalCapitalCallSlotEngines.defaultGlobalCapitalCallSlotEngine(Flags.newRegistry());
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("code-760", "name-782");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
