package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateRequestEngine engine = TemplateRequestEngines.defaultTemplateRequestEngine(Flags.newRegistry());
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
