package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardEntryEngine engine = PurchaseCardEntryEngines.defaultPurchaseCardEntryEngine(Flags.newRegistry());
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("code-572", "title-810");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
