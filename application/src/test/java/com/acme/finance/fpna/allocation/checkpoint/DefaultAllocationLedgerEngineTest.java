package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultAllocationLedgerEngine engine = DefaultAllocationLedgerEngines.defaultDefaultAllocationLedgerEngine(Flags.newRegistry());
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("code-940", "label-290");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
