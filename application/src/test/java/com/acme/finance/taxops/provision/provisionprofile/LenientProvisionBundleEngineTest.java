package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientProvisionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientProvisionBundleEngine engine = LenientProvisionBundleEngines.defaultLenientProvisionBundleEngine(Flags.newRegistry());
        LenientProvisionBundle item = LenientProvisionBundles.newLenientProvisionBundle("code-136", "name-245");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
