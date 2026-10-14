package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPurchaseCardPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPurchaseCardPolicyEngine engine = FallbackPurchaseCardPolicyEngines.defaultFallbackPurchaseCardPolicyEngine(Flags.newRegistry());
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("code-853", "name-924");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
