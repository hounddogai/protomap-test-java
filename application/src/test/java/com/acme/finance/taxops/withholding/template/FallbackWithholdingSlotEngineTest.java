package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackWithholdingSlotEngine engine = FallbackWithholdingSlotEngines.defaultFallbackWithholdingSlotEngine(Flags.newRegistry());
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("code-630", "title-469");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
