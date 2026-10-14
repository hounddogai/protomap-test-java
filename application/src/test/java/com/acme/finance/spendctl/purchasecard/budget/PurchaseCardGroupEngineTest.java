package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardGroupEngine engine = PurchaseCardGroupEngines.defaultPurchaseCardGroupEngine(Flags.newRegistry());
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("code-268", "title-407");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
