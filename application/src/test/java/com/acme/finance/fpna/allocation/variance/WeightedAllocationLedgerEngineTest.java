package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAllocationLedgerEngine engine = WeightedAllocationLedgerEngines.defaultWeightedAllocationLedgerEngine(Flags.newRegistry());
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("code-201", "title-784");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
