package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAttestationBaselineEngine engine = StrictAttestationBaselineEngines.defaultStrictAttestationBaselineEngine();
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
