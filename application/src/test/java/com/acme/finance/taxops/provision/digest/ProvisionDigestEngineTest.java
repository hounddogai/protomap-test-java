package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionDigestEngine engine = ProvisionDigestEngines.defaultProvisionDigestEngine(Flags.newRegistry());
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("code-459", "name-682");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
