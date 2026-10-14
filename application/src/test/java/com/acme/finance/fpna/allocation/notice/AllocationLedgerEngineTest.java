package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationLedgerEngine engine = AllocationLedgerEngines.defaultAllocationLedgerEngine();
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-654", "title-91");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
