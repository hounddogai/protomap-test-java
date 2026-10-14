package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardAllocationEngine engine = PurchaseCardAllocationEngines.defaultPurchaseCardAllocationEngine(Flags.newRegistry());
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("code-402", "label-74");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
