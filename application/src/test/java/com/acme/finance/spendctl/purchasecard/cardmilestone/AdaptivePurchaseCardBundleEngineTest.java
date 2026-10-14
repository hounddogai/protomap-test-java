package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptivePurchaseCardBundleEngine engine = AdaptivePurchaseCardBundleEngines.defaultAdaptivePurchaseCardBundleEngine(Flags.newRegistry());
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("code-233", "label-707");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
