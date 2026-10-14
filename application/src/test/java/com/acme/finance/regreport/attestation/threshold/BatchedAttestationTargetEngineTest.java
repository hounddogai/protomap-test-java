package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedAttestationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedAttestationTargetEngine engine = BatchedAttestationTargetEngines.defaultBatchedAttestationTargetEngine(Flags.newRegistry());
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("code-620", "label-306");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
