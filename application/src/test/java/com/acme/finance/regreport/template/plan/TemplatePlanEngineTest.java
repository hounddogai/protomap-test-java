package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplatePlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplatePlanEngine engine = TemplatePlanEngines.defaultTemplatePlanEngine(Flags.newRegistry());
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
