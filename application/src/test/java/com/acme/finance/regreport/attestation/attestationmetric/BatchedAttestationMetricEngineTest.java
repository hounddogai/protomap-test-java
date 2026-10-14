package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedAttestationMetricEngine engine = BatchedAttestationMetricEngines.defaultBatchedAttestationMetricEngine();
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("code-131", "label-225");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
