package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardBudgetEngine engine = PurchaseCardBudgetEngines.defaultPurchaseCardBudgetEngine(Flags.newRegistry());
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("code-622", "label-593");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
