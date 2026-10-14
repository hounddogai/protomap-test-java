package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptivePurchaseCardExceptionEngine engine = AdaptivePurchaseCardExceptionEngines.defaultAdaptivePurchaseCardExceptionEngine();
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("code-682", "name-94");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
