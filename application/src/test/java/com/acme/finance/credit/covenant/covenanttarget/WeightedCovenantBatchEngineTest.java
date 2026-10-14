package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedCovenantBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedCovenantBatchEngine engine = WeightedCovenantBatchEngines.defaultWeightedCovenantBatchEngine(Flags.newRegistry());
        WeightedCovenantBatch item = WeightedCovenantBatches.newWeightedCovenantBatch("code-614", "name-458");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
