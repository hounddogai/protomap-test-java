package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualAttestationSegmentEngine engine = ManualAttestationSegmentEngines.defaultManualAttestationSegmentEngine();
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("code-254", "title-162");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
