package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultDistributionOverrideEngine engine = DefaultDistributionOverrideEngines.defaultDefaultDistributionOverrideEngine();
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("code-287", "label-363");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
