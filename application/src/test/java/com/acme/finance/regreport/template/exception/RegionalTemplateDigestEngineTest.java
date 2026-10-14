package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalTemplateDigestEngine engine = RegionalTemplateDigestEngines.defaultRegionalTemplateDigestEngine();
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("code-741", "title-531");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
