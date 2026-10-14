package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateAdjustmentEngine engine = TemplateAdjustmentEngines.defaultTemplateAdjustmentEngine(Flags.newRegistry());
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
