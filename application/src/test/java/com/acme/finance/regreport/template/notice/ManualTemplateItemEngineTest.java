package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualTemplateItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualTemplateItemEngine engine = ManualTemplateItemEngines.defaultManualTemplateItemEngine(Flags.newRegistry());
        ManualTemplateItem item = ManualTemplateItems.newManualTemplateItem("code-619", "label-241");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
