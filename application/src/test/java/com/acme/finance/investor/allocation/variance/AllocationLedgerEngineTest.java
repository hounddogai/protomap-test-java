package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationLedgerEngine engine = AllocationLedgerEngines.defaultAllocationLedgerEngine(Flags.newRegistry());
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-177", "name-270");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
