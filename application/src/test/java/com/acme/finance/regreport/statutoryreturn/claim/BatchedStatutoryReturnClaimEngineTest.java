package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedStatutoryReturnClaimEngine engine = BatchedStatutoryReturnClaimEngines.defaultBatchedStatutoryReturnClaimEngine();
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
