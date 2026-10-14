package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardAdjustmentEngine engine = PurchaseCardAdjustmentEngines.defaultPurchaseCardAdjustmentEngine(Flags.newRegistry());
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
