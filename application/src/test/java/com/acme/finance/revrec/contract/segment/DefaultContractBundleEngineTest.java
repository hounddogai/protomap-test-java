package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultContractBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultContractBundleEngine engine = DefaultContractBundleEngines.defaultDefaultContractBundleEngine();
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("code-301", "name-719");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
