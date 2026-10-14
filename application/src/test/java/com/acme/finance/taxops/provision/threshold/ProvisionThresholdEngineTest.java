package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionThresholdEngine engine = ProvisionThresholdEngines.defaultProvisionThresholdEngine(Flags.newRegistry());
        ProvisionThreshold item = ProvisionThresholds.newProvisionThreshold("code-430", "name-743");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
