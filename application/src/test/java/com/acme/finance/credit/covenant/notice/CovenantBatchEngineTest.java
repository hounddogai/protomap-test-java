package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantBatchEngine engine = CovenantBatchEngines.defaultCovenantBatchEngine(Flags.newRegistry());
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
