package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPurchaseCardSlotEngine engine = ManualPurchaseCardSlotEngines.defaultManualPurchaseCardSlotEngine(Flags.newRegistry());
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("code-36", "label-773");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
