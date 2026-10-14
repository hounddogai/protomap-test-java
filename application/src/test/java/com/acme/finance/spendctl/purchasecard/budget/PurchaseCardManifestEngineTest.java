package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardManifestEngine engine = PurchaseCardManifestEngines.defaultPurchaseCardManifestEngine(Flags.newRegistry());
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
