package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnSlotEngine engine = TaxReturnSlotEngines.defaultTaxReturnSlotEngine(Flags.newRegistry());
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
