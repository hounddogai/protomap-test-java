package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictDistributionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictDistributionOverrideEngine engine = StrictDistributionOverrideEngines.defaultStrictDistributionOverrideEngine(Flags.newRegistry());
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
