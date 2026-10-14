package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalTemplateTierEngine engine = RegionalTemplateTierEngines.defaultRegionalTemplateTierEngine();
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("code-965", "name-592");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
