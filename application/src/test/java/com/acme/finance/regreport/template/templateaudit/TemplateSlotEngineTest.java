package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateSlotEngine engine = TemplateSlotEngines.defaultTemplateSlotEngine(Flags.newRegistry());
        TemplateSlot item = TemplateSlots.newTemplateSlot("code-509", "title-562");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
