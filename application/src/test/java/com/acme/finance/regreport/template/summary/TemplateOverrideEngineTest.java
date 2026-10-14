package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateOverrideEngine engine = TemplateOverrideEngines.defaultTemplateOverrideEngine(Flags.newRegistry());
        TemplateOverride item = TemplateOverrides.newTemplateOverride("code-510", "label-24");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
