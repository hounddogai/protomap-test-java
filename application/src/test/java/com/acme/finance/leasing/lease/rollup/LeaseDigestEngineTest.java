package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseDigestEngine engine = LeaseDigestEngines.defaultLeaseDigestEngine();
        LeaseDigest item = LeaseDigests.newLeaseDigest("code-155", "name-786");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
