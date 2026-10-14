package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingExposureTargetEngine engine = PendingExposureTargetEngines.defaultPendingExposureTargetEngine();
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
