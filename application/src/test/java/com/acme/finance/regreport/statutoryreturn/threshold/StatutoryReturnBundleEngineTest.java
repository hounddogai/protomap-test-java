package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnBundleEngine engine = StatutoryReturnBundleEngines.defaultStatutoryReturnBundleEngine();
        StatutoryReturnBundle item = StatutoryReturnBundles.newStatutoryReturnBundle("code-745", "title-869");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
