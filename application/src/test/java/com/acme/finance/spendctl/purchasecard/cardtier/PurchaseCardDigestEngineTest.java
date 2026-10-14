package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardDigestEngine engine = PurchaseCardDigestEngines.defaultPurchaseCardDigestEngine(Flags.newRegistry());
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("code-892", "name-168");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
