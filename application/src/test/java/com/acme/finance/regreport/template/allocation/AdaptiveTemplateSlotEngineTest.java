package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveTemplateSlotEngine engine = AdaptiveTemplateSlotEngines.defaultAdaptiveTemplateSlotEngine(Flags.newRegistry());
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("code-564", "name-366");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
