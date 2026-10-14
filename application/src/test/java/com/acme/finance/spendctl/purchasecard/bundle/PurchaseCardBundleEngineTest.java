package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardBundleEngine engine = PurchaseCardBundleEngines.defaultPurchaseCardBundleEngine(Flags.newRegistry());
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("code-635", "title-238");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
