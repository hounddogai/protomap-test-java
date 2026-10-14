package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictNavDigestEngine engine = StrictNavDigestEngines.defaultStrictNavDigestEngine();
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("code-739", "label-516");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
