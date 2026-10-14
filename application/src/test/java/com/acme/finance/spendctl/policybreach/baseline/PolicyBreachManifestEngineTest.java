package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachManifestEngine engine = PolicyBreachManifestEngines.defaultPolicyBreachManifestEngine(Flags.newRegistry());
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("code-630", "label-284");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
