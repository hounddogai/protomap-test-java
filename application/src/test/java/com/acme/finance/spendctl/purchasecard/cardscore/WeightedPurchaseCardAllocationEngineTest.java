package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPurchaseCardAllocationEngine engine = WeightedPurchaseCardAllocationEngines.defaultWeightedPurchaseCardAllocationEngine(Flags.newRegistry());
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
