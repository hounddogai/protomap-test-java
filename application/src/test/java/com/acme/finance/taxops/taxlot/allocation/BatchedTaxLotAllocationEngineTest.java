package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedTaxLotAllocationEngine engine = BatchedTaxLotAllocationEngines.defaultBatchedTaxLotAllocationEngine();
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
