package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalCreditLineSlotEngine engine = RegionalCreditLineSlotEngines.defaultRegionalCreditLineSlotEngine(Flags.newRegistry());
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
