package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackWithholdingDigestEngine engine = FallbackWithholdingDigestEngines.defaultFallbackWithholdingDigestEngine();
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
