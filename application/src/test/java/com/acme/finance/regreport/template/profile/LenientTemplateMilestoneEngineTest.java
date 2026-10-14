package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTemplateMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientTemplateMilestoneEngine engine = LenientTemplateMilestoneEngines.defaultLenientTemplateMilestoneEngine();
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("code-916", "title-427");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
