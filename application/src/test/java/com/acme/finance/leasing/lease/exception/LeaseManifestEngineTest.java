package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseManifestEngine engine = LeaseManifestEngines.defaultLeaseManifestEngine();
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
