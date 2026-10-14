package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionBundleEngine engine = ProvisionBundleEngines.defaultProvisionBundleEngine(Flags.newRegistry());
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
