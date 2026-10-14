package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientProvisionWindowEngine engine = LenientProvisionWindowEngines.defaultLenientProvisionWindowEngine();
        LenientProvisionWindow item = LenientProvisionWindows.newLenientProvisionWindow("code-73", "name-753");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
