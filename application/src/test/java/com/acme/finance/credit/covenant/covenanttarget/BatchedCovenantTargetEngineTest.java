package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedCovenantTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCovenantTargetEngine engine = BatchedCovenantTargetEngines.defaultBatchedCovenantTargetEngine(Flags.newRegistry());
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("code-523", "label-892");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
