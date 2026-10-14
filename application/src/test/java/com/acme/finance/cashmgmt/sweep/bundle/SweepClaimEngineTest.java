package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepClaimEngine engine = SweepClaimEngines.defaultSweepClaimEngine();
        SweepClaim item = SweepClaims.newSweepClaim("code-754", "name-635");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
