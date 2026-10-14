package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyReceiptAllocationEngine engine = LegacyReceiptAllocationEngines.defaultLegacyReceiptAllocationEngine();
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("code-903", "label-407");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
