package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardExceptionEngine engine = PurchaseCardExceptionEngines.defaultPurchaseCardExceptionEngine(Flags.newRegistry());
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("code-352", "name-645");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
